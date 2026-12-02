public class SzyfrujKwadratem {
    private String tekstDoZaszyfrowania;
    private String tekstZaszyfrowany = "";
    private int bokKwadratu;

    public SzyfrujKwadratem(String tekstDoZaszyfrowania) {
        this.tekstDoZaszyfrowania = tekstDoZaszyfrowania;
    }

    public void szyfrujKwadratem(){
        while(bokKwadratu*bokKwadratu < tekstDoZaszyfrowania.length()){
            bokKwadratu++;
        }
        for(int i = tekstDoZaszyfrowania.length(); i < bokKwadratu*bokKwadratu; i++){
            tekstDoZaszyfrowania+="_";
        }
        for(int i = 0; i < bokKwadratu; i++){
            for(int j = i; j < tekstDoZaszyfrowania.length(); j+=bokKwadratu){
                tekstZaszyfrowany= tekstZaszyfrowany + tekstDoZaszyfrowania.charAt(j);
            }
        }
        System.out.println(tekstZaszyfrowany);
    }
}
