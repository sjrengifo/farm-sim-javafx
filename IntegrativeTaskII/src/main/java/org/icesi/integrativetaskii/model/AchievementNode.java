package org.icesi.integrativetaskii.model;

public class AchievementNode {
    private Achievement achievement;
    private AchievementNode left;
    private AchievementNode right;

    public AchievementNode(Achievement achievement) {
        this.achievement = achievement;
        this.left = null;
        this.right = null;
    }

    public Achievement getAchievement() {
        return achievement;
    }

    public AchievementNode getLeft() {
        return left;
    }

    public AchievementNode getRight() {
        return right;
    }

    public void setLeft(AchievementNode left) {
        this.left = left;
    }

    public void setRight(AchievementNode right) {
        this.right = right;
    }
}

