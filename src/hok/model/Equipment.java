package hok.model;

import hok.enums.EquipmentType;
import hok.interfacepkg.Reportable;

public class Equipment implements Reportable {
    private String equipmentId;
    private String name;
    private EquipmentType equipmentType;
    private int price;
    private int usageCount;
    private double averageRating;
    private String description;

    public Equipment(String equipmentId, String name, EquipmentType equipmentType, int price, int usageCount,
                     double averageRating, String description) {
        this.equipmentId = equipmentId;
        this.name = name;
        this.equipmentType = equipmentType;
        setPrice(price);
        setUsageCount(usageCount);
        setAverageRating(averageRating);
        this.description = description;
    }

    public String getEquipmentId() {
        return equipmentId;
    }

    public void setEquipmentId(String equipmentId) {
        this.equipmentId = equipmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public EquipmentType getEquipmentType() {
        return equipmentType;
    }

    public void setEquipmentType(EquipmentType equipmentType) {
        this.equipmentType = equipmentType;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = Math.max(0, price);
    }

    public int getUsageCount() {
        return usageCount;
    }

    public void setUsageCount(int usageCount) {
        this.usageCount = Math.max(0, usageCount);
    }

    public double getAverageRating() {
        return averageRating;
    }

    public void setAverageRating(double averageRating) {
        if (averageRating < 0) {
            this.averageRating = 0;
        } else if (averageRating > 5) {
            this.averageRating = 5;
        } else {
            this.averageRating = averageRating;
        }
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String getReport() {
        return String.format(
                "Equipment[id=%s, name=%s, type=%s, price=%d, usage=%d, rating=%.2f, description=%s]",
                equipmentId, name, equipmentType.getDisplayName(), price, usageCount, averageRating, description
        );
    }
}
