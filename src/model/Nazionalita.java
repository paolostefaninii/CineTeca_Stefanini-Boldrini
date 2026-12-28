package model;

public enum Nazionalita {
    IT("Italia"),
    FR("Francia"),
    DE("Germania"),
    ES("Spagna"),
    PT("Portogallo"),
    GB("Regno Unito"),
    IE("Irlanda"),
    CH("Svizzera"),
    AT("Austria"),
    BE("Belgio"),
    NL("Paesi Bassi"),
    LU("Lussemburgo"),
    PL("Polonia"),
    CZ("Repubblica Ceca"),
    SK("Slovacchia"),
    HU("Ungheria"),
    RO("Romania"),
    BG("Bulgaria"),
    GR("Grecia"),
    HR("Croazia"),
    SI("Slovenia"),
    RS("Serbia"),
    AL("Albania"),
    UA("Ucraina"),
    RU("Russia"),
    SE("Svezia"),
    NO("Norvegia"),
    DK("Danimarca"),
    FI("Finlandia"),
    IS("Islanda"),
    USA("Stati Uniti"),
    CA("Canada"),
    MX("Messico"),
    BR("Brasile"),
    AR("Argentina"),
    CL("Cile"),
    CO("Colombia"),
    PE("Perù"),
    VE("Venezuela"),
    EC("Ecuador"),
    UY("Uruguay"),
    CU("Cuba"),
    CN("Cina"),
    JP("Giappone"),
    KR("Corea del Sud"),
    IN("India"),
    PK("Pakistan"),
    BD("Bangladesh"),
    ID("Indonesia"),
    PH("Filippine"),
    VN("Vietnam"),
    TH("Thailandia"),
    MY("Malesia"),
    SG("Singapore"),
    SA("Arabia Saudita"),
    AE("Emirati Arabi Uniti"),
    IL("Israele"),
    IR("Iran"),
    TR("Turchia"),
    EG("Egitto"),
    MA("Marocco"),
    DZ("Algeria"),
    TN("Tunisia"),
    NG("Nigeria"),
    GH("Ghana"),
    KE("Kenya"),
    ET("Etiopia"),
    ZA("Sudafrica"),
    SN("Senegal"),
    AU("Australia"),
    NZ("Nuova Zelanda"),
    FJ("Figi");

    private final String paese;

    Nazionalita(String paese) {
        this.paese = paese;
    }

    public String getPaese() {
        return paese;
    }

    @Override
    public String toString() {
        return paese;
    }
}