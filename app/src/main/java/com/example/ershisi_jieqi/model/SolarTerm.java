package com.example.ershisi_jieqi.model;

public class SolarTerm {
    private int id;
    private String name;
    private String pinyin;
    private String imageUrl;
    private int solarLongitude;
    private String gregorianDate;
    private String meaning;
    private String climateFeatures;
    private String description;
    private String customs;
    private String healthTips;
    private String season;
    private int sortOrder;
    private boolean isFavorite;

    public SolarTerm() {}

    public SolarTerm(int id, String name, String pinyin, String imageUrl, int solarLongitude,
                     String gregorianDate, String meaning, String climateFeatures,
                     String description, String customs, String healthTips, String season, int sortOrder) {
        this.id = id;
        this.name = name;
        this.pinyin = pinyin;
        this.imageUrl = imageUrl;
        this.solarLongitude = solarLongitude;
        this.gregorianDate = gregorianDate;
        this.meaning = meaning;
        this.climateFeatures = climateFeatures;
        this.description = description;
        this.customs = customs;
        this.healthTips = healthTips;
        this.season = season;
        this.sortOrder = sortOrder;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPinyin() { return pinyin; }
    public void setPinyin(String pinyin) { this.pinyin = pinyin; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public int getSolarLongitude() { return solarLongitude; }
    public void setSolarLongitude(int solarLongitude) { this.solarLongitude = solarLongitude; }

    public String getGregorianDate() { return gregorianDate; }
    public void setGregorianDate(String gregorianDate) { this.gregorianDate = gregorianDate; }

    public String getMeaning() { return meaning; }
    public void setMeaning(String meaning) { this.meaning = meaning; }

    public String getClimateFeatures() { return climateFeatures; }
    public void setClimateFeatures(String climateFeatures) { this.climateFeatures = climateFeatures; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCustoms() { return customs; }
    public void setCustoms(String customs) { this.customs = customs; }

    public String getHealthTips() { return healthTips; }
    public void setHealthTips(String healthTips) { this.healthTips = healthTips; }

    public String getSeason() { return season; }
    public void setSeason(String season) { this.season = season; }

    public int getSortOrder() { return sortOrder; }
    public void setSortOrder(int sortOrder) { this.sortOrder = sortOrder; }

    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}
