package Projectmandiri;

public class RotiKopi extends MenuRoti {
     private String levelKopi; 
 
    public RotiKopi(String nama, int harga, String levelKopi) { 
        super(nama, harga); 
        this.levelKopi = levelKopi; 
    } 
 
    public String getLevelKopi() { 
        return this.levelKopi; 
    } 
    public void setLevelKopi(String levelKopi) { 
        this.levelKopi = levelKopi; 
    } 
 
    
}
