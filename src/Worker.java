public final class Worker {
    private final Integer workerId;
    private final String workerName;
    private final Address address;

    public Worker(Integer workerIdId, String workerName, Address address) {
        this.workerId = workerIdId;
        this.workerName = workerName;
        this.address = new Address(address);
    }

    public Integer getWorkerId() {
        return workerId;
    }

    public String getWorkerNameName() {
        return workerName;
    }

    public Address getAddress() {
        return new Address(address);
    }

    @Override
    public String toString() {
        return "Worker{" +
                "workerId=" + workerId +
                ", workerName='" + workerName + '\'' +
                ", address=" + address.getFirstLine() + ", " + address.getPinCode() + ", " + address.getSecondLine() +
                '}';
    }
}