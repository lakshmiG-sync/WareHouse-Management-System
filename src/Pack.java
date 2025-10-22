public class Pack {
    private String packId;
    private PickList pickList;
    private boolean sealed;

    public Pack(String packId, PickList pickList) {
        this.packId = packId;
        this.pickList = pickList;
        this.sealed = false;
    }

    public String getPackId() { return packId; }
    public PickList getPickList() { return pickList; }
    public boolean isSealed() { return sealed; }

    public void seal() throws InvalidOperationException {
        if (!pickList.isCompleted()) throw new InvalidOperationException("Cannot seal before pick complete");
        sealed = true;
    }

    @Override
    public String toString() {
        return "Pack " + packId + " Sealed:" + sealed;
    }
}
