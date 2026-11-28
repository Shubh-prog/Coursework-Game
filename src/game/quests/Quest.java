package game.quests;

public class Quest implements Comparable<Quest> {
    private QuestType type;
    private int target;
    private int progress;

    public Quest(QuestType type, int target) {
        this.type = type;
        this.target = target;
        this.progress = 0;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public QuestType getType() {
        return type;
    }

    public int getTarget() {
        return target;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((type == null) ? 0 : type.hashCode());
        result = prime * result + target;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Quest other = (Quest) obj;
        if (type != other.type)
            return false;
        if (target != other.target)
            return false;
        return true;
    }

    @Override
    public String toString() {
        String desc;
        switch (type) {
            case DEFEAT:
                desc = "Defeat " + target + " enemies";
                break;
            case COLLECT:
                desc = "Collect " + target + " items";
                break;
            case RECRUIT:
                desc = "Recruit " + target + " party members";
                break;
            default:
                desc = type + " " + target;
                break;
        }
        return desc + " (" + progress + "/" + target + ")";
    }

    @Override
    public int compareTo(Quest other) {
        if (this.type == other.type) {
            return Integer.compare(this.target, other.target);
        } else {
            return this.type.compareTo(other.type);
        }
    }

}
