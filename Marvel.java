class Marvel {

    private int characterId;
    private String characterName;
    private String alias;
    private String universe;     
    private String team;         
    private boolean isHero;
    private int powerLevel;      

    public void setCharacterId(int characterId) {
        this.characterId = characterId;
    }

    public int getCharacterId() {
        return this.characterId;
    }

    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }

    public String getCharacterName() {
        return this.characterName;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getAlias() {
        return this.alias;
    }

    public void setUniverse(String universe) {
        this.universe = universe;
    }

    public String getUniverse() {
        return this.universe;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getTeam() {
        return this.team;
    }

    public void setHero(boolean hero) {
        this.isHero = hero;
    }

    public boolean isHero() {
        return this.isHero;
    }

    public void setPowerLevel(int powerLevel) {
        this.powerLevel = powerLevel;
    }

    public int getPowerLevel() {
        return this.powerLevel;
    }
}
