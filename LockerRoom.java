public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be at least 1");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalArgumentException("locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("student cannot be null");
        }
        if (findLockerByStudentName(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }

        Locker bestLocker = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (bestLocker == null || current.getSize() < bestLocker.getSize()) {
                    bestLocker = current;
                }
            }
        }

        if (bestLocker == null) {
            throw new IllegalArgumentException("no suitable locker for " + student.getName());
        }

        bestLocker.put(student);
        return bestLocker;
    }

    public Locker take(String name) {
        Locker locker = findLockerByStudentName(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        locker.take();
        return locker;
    }

    public Locker where(String name) {
        Locker locker = findLockerByStudentName(name);
        if (locker == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        return locker;
    }

    private Locker findLockerByStudentName(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }

    public void printLockers() {
        for (int i = 0; i < count; i++) {
            System.out.println(lockers[i]);
        }
    }

    public void printReport() {
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyInOccupied = 0;

        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            System.out.println(l);
            if (l.isFree()) {
                freeVolume += l.getSize();
            } else {
                occupiedCount++;
                occupiedVolume += l.getSize();
                bagsVolume += l.getOwner().getBagSize();
                emptyInOccupied += l.getEmptySpace();
            }
        }

        System.out.println("Occupied lockers: " + occupiedCount + " of " + count);
        System.out.println("Free volume: " + freeVolume + " l");
        System.out.println("Occupied volume: " + occupiedVolume
                + " l (bags " + bagsVolume + " l, empty " + emptyInOccupied + " l)");
    }
}