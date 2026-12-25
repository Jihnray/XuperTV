package com.module.bean;

import android.content.Context;
import android.text.TextUtils;
import ca.l1;
import com.module.R;
import java.util.HashMap;
import k2.a;
import kotlin.jvm.internal.k;
import me.l;
import ua.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class AudioInfoUtil {
    public static final int SUBTITLE_COLOR_BLACK = 3;
    public static final int SUBTITLE_COLOR_WHITE = 2;
    public static final int SUBTITLE_COLOR_YELLOW = 1;
    public static final int SUBTITLE_SIZE_BIG = 2;
    public static final int SUBTITLE_SIZE_NORMAL = 1;
    public static final int SUBTITLE_SIZE_SMALL = 3;
    public static final AudioInfoUtil INSTANCE = new AudioInfoUtil();
    private static boolean SUBTITLE_SWITCH = true;
    private static final HashMap<String, Boolean> recordSubtitleSwitch = new HashMap<>();
    private static final HashMap<String, RecordAudioInfoBean> recordAudioMap = new HashMap<>();
    private static final HashMap<String, RecordSubtitleInfoBean> recordSubTitleMap = new HashMap<>();
    private static final HashMap<String, Integer> recordSubtitleColorMap = new HashMap<>();
    private static final HashMap<String, Integer> recordSubtitleSizeMap = new HashMap<>();
    private static final HashMap<String, String> recordRealAudioMap = new HashMap<>();

    private AudioInfoUtil() {
    }

    public final String getTranslateString(String str) {
        k.f(str, "language");
        Context contextA = c.b.a();
        if (k.a(str, "zh_HK")) {
            String string = contextA.getString(R.string.language_zh_HK);
            k.e(string, "mContext.getString(R.string.language_zh_HK)");
            return string;
        }
        if (k.a(str, "hi") ? true : k.a(str, "hin")) {
            String string2 = contextA.getString(R.string.language_hi);
            k.e(string2, "mContext.getString(R.string.language_hi)");
            return string2;
        }
        if (k.a(str, "ms")) {
            String string3 = contextA.getString(R.string.language_ms);
            k.e(string3, "mContext.getString(R.string.language_ms)");
            return string3;
        }
        if (k.a(str, "chi") ? true : k.a(str, "zh")) {
            String string4 = contextA.getString(R.string.audio_zh);
            k.e(string4, "mContext.getString(R.string.audio_zh)");
            return string4;
        }
        if (k.a(str, "por") ? true : k.a(str, "pt")) {
            String string5 = contextA.getString(R.string.language_pt);
            k.e(string5, "mContext.getString(R.string.language_pt)");
            return string5;
        }
        if (k.a(str, "eng") ? true : k.a(str, "en")) {
            String string6 = contextA.getString(R.string.language_en);
            k.e(string6, "mContext.getString(R.string.language_en)");
            return string6;
        }
        if (k.a(str, "spa") ? true : k.a(str, "es")) {
            String string7 = contextA.getString(R.string.language_es);
            k.e(string7, "mContext.getString(R.string.language_es)");
            return string7;
        }
        int iHashCode = str.hashCode();
        if ((iHashCode == -609604910 ? str.equals("fra (t)") : iHashCode == 3276 ? str.equals("fr") : iHashCode == 101657 && str.equals("fre")) ? true : k.a(str, "fre (b)")) {
            String string8 = contextA.getString(R.string.language_fr);
            k.e(string8, "mContext.getString(R.string.language_fr)");
            return string8;
        }
        if (k.a(str, "ara") ? true : k.a(str, "ar")) {
            String string9 = contextA.getString(R.string.audio_ara);
            k.e(string9, "mContext.getString(R.string.audio_ara)");
            return string9;
        }
        if (k.a(str, "ita") ? true : k.a(str, "it")) {
            String string10 = contextA.getString(R.string.audio_ita);
            k.e(string10, "mContext.getString(R.string.audio_ita)");
            return string10;
        }
        if (k.a(str, "dut")) {
            String string11 = contextA.getString(R.string.audio_dut);
            k.e(string11, "mContext.getString(R.string.audio_dut)");
            return string11;
        }
        if (k.a(str, "ger") ? true : k.a(str, "ger (b)")) {
            String string12 = contextA.getString(R.string.audio_ger);
            k.e(string12, "mContext.getString(R.string.audio_ger)");
            return string12;
        }
        if (k.a(str, "heb") ? true : k.a(str, "he")) {
            String string13 = contextA.getString(R.string.audio_heb);
            k.e(string13, "mContext.getString(R.string.audio_heb)");
            return string13;
        }
        if (k.a(str, "jpn") ? true : k.a(str, "ja")) {
            String string14 = contextA.getString(R.string.audio_jpn);
            k.e(string14, "mContext.getString(R.string.audio_jpn)");
            return string14;
        }
        if (k.a(str, "aar") ? true : k.a(str, "aa")) {
            return "Afar";
        }
        if (k.a(str, "abk") ? true : k.a(str, "ab")) {
            return "Abkhazian";
        }
        if (k.a(str, "ace")) {
            return "Achinese";
        }
        if (k.a(str, "ach")) {
            return "Acoli";
        }
        if (k.a(str, "ada")) {
            return "Adangme";
        }
        if (k.a(str, "ady")) {
            return "Adyghe";
        }
        if (k.a(str, "afa")) {
            return "Afro-Asiatic";
        }
        if (k.a(str, "afh")) {
            return "Afrihili";
        }
        if (k.a(str, "afr") ? true : k.a(str, "af")) {
            return "Afrikaans";
        }
        if (k.a(str, "ain")) {
            return "Ainu";
        }
        if (k.a(str, "aka") ? true : k.a(str, "ak")) {
            return "Akan";
        }
        if (k.a(str, "akk")) {
            return "Akkadian";
        }
        if (!(k.a(str, "alb") ? true : k.a(str, "sq"))) {
            if (k.a(str, "ale")) {
                return "Aleut";
            }
            if (k.a(str, "alg")) {
                return "Algonquian languages";
            }
            if (k.a(str, "alt")) {
                return "Southern Altai";
            }
            if (k.a(str, "amh") ? true : k.a(str, "am")) {
                return "Amharic";
            }
            if (k.a(str, "ang")) {
                return "Old English";
            }
            if (k.a(str, "anp")) {
                return "Angika";
            }
            if (k.a(str, "apa")) {
                return "Apache languages";
            }
            if (k.a(str, "arc")) {
                return "Official Aramaic";
            }
            if (k.a(str, "arg") ? true : k.a(str, "an")) {
                return "Aragonese";
            }
            if (k.a(str, "arm (b)") ? true : k.a(str, "hy") ? true : k.a(str, "arm")) {
                return "Armenian";
            }
            if (k.a(str, "arn")) {
                return "Mapudungun";
            }
            if (k.a(str, "arp")) {
                return "Arapaho";
            }
            if (k.a(str, "art (r)") ? true : k.a(str, "art")) {
                return "Artificial";
            }
            if (k.a(str, "arw")) {
                return "Arawak";
            }
            if (k.a(str, "asm") ? true : k.a(str, "as")) {
                return "Assamese";
            }
            if (k.a(str, "ast")) {
                return "Asturian";
            }
            if (k.a(str, "ath (g)") ? true : k.a(str, "ath")) {
                return "Athapascan languages";
            }
            if (k.a(str, "aus (g)") ? true : k.a(str, "aus")) {
                return "Australian languages";
            }
            if (k.a(str, "ava") ? true : k.a(str, "av")) {
                return "Avaric";
            }
            if (k.a(str, "ave") ? true : k.a(str, "ae")) {
                return "Avestan";
            }
            if (k.a(str, "awa")) {
                return "Awadhi";
            }
            if (k.a(str, "aym") ? true : k.a(str, "ay")) {
                return "Aymara";
            }
            if (k.a(str, "aze") ? true : k.a(str, "az")) {
                return "Azerbaijani";
            }
            if (k.a(str, "bad (c)") ? true : k.a(str, "bad")) {
                return "Banda languages";
            }
            if (k.a(str, "bai (g)") ? true : k.a(str, "bai")) {
                return "Bamileke languages";
            }
            if (k.a(str, "bak") ? true : k.a(str, "ba")) {
                return "Bashkir";
            }
            if (k.a(str, "bal")) {
                return "Baluchi";
            }
            if (k.a(str, "bam") ? true : k.a(str, "bm")) {
                return "Bambara";
            }
            if (k.a(str, "ban")) {
                return "Balinese";
            }
            String str2 = "Basque";
            if (!(k.a(str, "baq (b)") ? true : k.a(str, "eu") ? true : k.a(str, "baq"))) {
                if (k.a(str, "bas")) {
                    return "Basa (Cameroon)";
                }
                if (k.a(str, "bat (r)") ? true : k.a(str, "bat")) {
                    return "Baltic";
                }
                if (k.a(str, "bej")) {
                    return "Beja";
                }
                if (k.a(str, "bel") ? true : k.a(str, "be")) {
                    return "Belarusian";
                }
                if (k.a(str, "bem")) {
                    return "Bemba";
                }
                if (k.a(str, "ben") ? true : k.a(str, "bn")) {
                    return "Bengali";
                }
                if (k.a(str, "ber (r)") ? true : k.a(str, "ber")) {
                    return "Berber";
                }
                if (k.a(str, "bho")) {
                    return "Bhojpuri";
                }
                if (k.a(str, "bih (c)") ? true : k.a(str, "bh") ? true : k.a(str, "bih")) {
                    return "Bihari";
                }
                if (k.a(str, "bik")) {
                    return "Bikol";
                }
                if (k.a(str, "bin")) {
                    return "Bini";
                }
                if (k.a(str, "bis") ? true : k.a(str, "bi")) {
                    return "Bislama";
                }
                if (k.a(str, "bla")) {
                    return "Siksika";
                }
                if (k.a(str, "bnt (r)") ? true : k.a(str, "bnt")) {
                    return "Bantu";
                }
                if (!(k.a(str, "bod (t)") ? true : k.a(str, "bo") ? true : k.a(str, "bod"))) {
                    if (k.a(str, "bos") ? true : k.a(str, "bs")) {
                        return "Bosnian";
                    }
                    if (k.a(str, "bra")) {
                        return "Braj";
                    }
                    if (k.a(str, "bre") ? true : k.a(str, "br")) {
                        return "Breton";
                    }
                    if (k.a(str, "btk (c)")) {
                        return "Batak languages";
                    }
                    if (k.a(str, "bua")) {
                        return "Buriat";
                    }
                    if (k.a(str, "bug")) {
                        return "Buginese";
                    }
                    if (k.a(str, "bul") ? true : k.a(str, "bg")) {
                        return "Bulgarian";
                    }
                    String str3 = "Burmese";
                    if (!(k.a(str, "bur (b)") ? true : k.a(str, "my"))) {
                        if (k.a(str, "byn")) {
                            return "Bilin";
                        }
                        if (k.a(str, "cad")) {
                            return "Caddo";
                        }
                        if (k.a(str, "cai (r)")) {
                            return "Central American Indian";
                        }
                        if (k.a(str, "car")) {
                            return "Galibi Carib";
                        }
                        if (k.a(str, "cat") ? true : k.a(str, "ca")) {
                            return "Catalan";
                        }
                        if (k.a(str, "cau (r)")) {
                            return "Caucasian";
                        }
                        if (k.a(str, "ceb")) {
                            return "Cebuano";
                        }
                        if (k.a(str, "cel (r)")) {
                            return "Celtic";
                        }
                        String str4 = "Czech";
                        if (!(k.a(str, "ces (t)") ? true : k.a(str, "cs"))) {
                            if (k.a(str, "cha") ? true : k.a(str, "ch")) {
                                return "Chamorro";
                            }
                            if (k.a(str, "chb")) {
                                return "Chibcha";
                            }
                            if (k.a(str, "che") ? true : k.a(str, "ce")) {
                                return "Chechen";
                            }
                            if (k.a(str, "chg")) {
                                return "Chagatai";
                            }
                            if (k.a(str, "chk")) {
                                return "Chuukese";
                            }
                            if (k.a(str, "chm")) {
                                return "Mari";
                            }
                            if (k.a(str, "chn")) {
                                return "Chinook jargon";
                            }
                            if (k.a(str, "cho")) {
                                return "Choctaw";
                            }
                            if (k.a(str, "chp")) {
                                return "Chipewyan";
                            }
                            if (k.a(str, "chr")) {
                                return "Cherokee";
                            }
                            if (k.a(str, "chu") ? true : k.a(str, "cu")) {
                                return "Church Slavic";
                            }
                            if (k.a(str, "chv") ? true : k.a(str, "cv")) {
                                return "Chuvash";
                            }
                            if (k.a(str, "chy")) {
                                return "Cheyenne";
                            }
                            if (k.a(str, "cmc (g)")) {
                                return "Chamic languages";
                            }
                            if (k.a(str, "cop")) {
                                return "Coptic";
                            }
                            if (k.a(str, "cor") ? true : k.a(str, "kw")) {
                                return "Cornish";
                            }
                            if (k.a(str, "cos") ? true : k.a(str, "co")) {
                                return "Corsican";
                            }
                            if (k.a(str, "cpe (r)")) {
                                return "Creoles and pidgins, English based";
                            }
                            if (k.a(str, "cpf (r)")) {
                                return "Creoles and pidgins, French-based";
                            }
                            if (k.a(str, "cpp (r)")) {
                                return "Creoles and pidgins, Portuguese-based";
                            }
                            if (k.a(str, "cre") ? true : k.a(str, "cr")) {
                                return "Cree";
                            }
                            if (k.a(str, "crh")) {
                                return "Crimean Tatar";
                            }
                            if (k.a(str, "crp (r)")) {
                                return "Creoles and pidgins";
                            }
                            if (k.a(str, "csb")) {
                                return "Kashubian";
                            }
                            if (k.a(str, "cus (r)")) {
                                return "Cushitic (Other)";
                            }
                            if (!(k.a(str, "cym (t)") ? true : k.a(str, "cy"))) {
                                if (!k.a(str, "cze (b)")) {
                                    if (k.a(str, "dak")) {
                                        return "Dakota";
                                    }
                                    if (k.a(str, "dan") ? true : k.a(str, "da")) {
                                        return "Danish";
                                    }
                                    if (k.a(str, "dar")) {
                                        return "Dargwa";
                                    }
                                    if (k.a(str, "day (c)")) {
                                        return "Land Dayak languages";
                                    }
                                    if (k.a(str, "del")) {
                                        return "Delaware";
                                    }
                                    if (k.a(str, "den")) {
                                        return "Slave";
                                    }
                                    if (k.a(str, "deu (t)") ? true : k.a(str, "de")) {
                                        return "German";
                                    }
                                    if (k.a(str, "dgr")) {
                                        return "Dogrib";
                                    }
                                    if (k.a(str, "din")) {
                                        return "Dinka";
                                    }
                                    if (k.a(str, "div") ? true : k.a(str, "dv")) {
                                        return "Dhivehi";
                                    }
                                    if (k.a(str, "doi")) {
                                        return "Dogri (macrolanguage)";
                                    }
                                    if (k.a(str, "dra (r)")) {
                                        return "Dravidian";
                                    }
                                    if (k.a(str, "dsb")) {
                                        return "Lower Sorbian";
                                    }
                                    if (k.a(str, "dua")) {
                                        return "Duala";
                                    }
                                    if (k.a(str, "dum")) {
                                        return "Middle Dutch";
                                    }
                                    str4 = "Dutch";
                                    if (!(k.a(str, "dut (b)") ? true : k.a(str, "nl"))) {
                                        if (k.a(str, "dyu")) {
                                            return "Dyula";
                                        }
                                        if (k.a(str, "dzo") ? true : k.a(str, "dz")) {
                                            return "Dzongkha";
                                        }
                                        if (k.a(str, "efi")) {
                                            return "Efik";
                                        }
                                        if (k.a(str, "egy")) {
                                            return "Egyptian";
                                        }
                                        if (k.a(str, "eka")) {
                                            return "Ekajuk";
                                        }
                                        String str5 = "Modern Greek";
                                        if (!(k.a(str, "ell (t)") ? true : k.a(str, "el"))) {
                                            if (k.a(str, "elx")) {
                                                return "Elamite";
                                            }
                                            if (k.a(str, "enm")) {
                                                return "Middle English ";
                                            }
                                            if (k.a(str, "epo") ? true : k.a(str, "eo")) {
                                                return "Esperanto";
                                            }
                                            if (k.a(str, "est") ? true : k.a(str, "et")) {
                                                return "Estonian";
                                            }
                                            if (!(k.a(str, "eus (t)") ? true : k.a(str, "eus"))) {
                                                if (k.a(str, "ewe") ? true : k.a(str, "ee")) {
                                                    return "Ewe";
                                                }
                                                if (k.a(str, "ewo")) {
                                                    return "Ewondo";
                                                }
                                                if (k.a(str, "fan")) {
                                                    return "Fang";
                                                }
                                                if (k.a(str, "fao") ? true : k.a(str, "fo")) {
                                                    return "Faroese";
                                                }
                                                str2 = "Persian";
                                                if (!(k.a(str, "fas (t)") ? true : k.a(str, "fa"))) {
                                                    if (k.a(str, "fat")) {
                                                        return "Fanti";
                                                    }
                                                    if (k.a(str, "fij") ? true : k.a(str, "fj")) {
                                                        return "Fijian";
                                                    }
                                                    if (k.a(str, "fil")) {
                                                        return "Filipino";
                                                    }
                                                    if (k.a(str, "fin") ? true : k.a(str, "fi")) {
                                                        return "Finnish";
                                                    }
                                                    if (k.a(str, "fiu (r)")) {
                                                        return "Finno-Ugrian";
                                                    }
                                                    if (k.a(str, "fon")) {
                                                        return "Fon";
                                                    }
                                                    if (k.a(str, "frm")) {
                                                        return "Middle French";
                                                    }
                                                    if (k.a(str, "fro")) {
                                                        return "Old French";
                                                    }
                                                    if (k.a(str, "frr")) {
                                                        return "Northern Frisian";
                                                    }
                                                    if (k.a(str, "frs")) {
                                                        return "Eastern Frisian";
                                                    }
                                                    if (k.a(str, "fry") ? true : k.a(str, "fy")) {
                                                        return "Western Frisian";
                                                    }
                                                    if (k.a(str, "ful") ? true : k.a(str, "ff")) {
                                                        return "Fulah";
                                                    }
                                                    if (k.a(str, "fur")) {
                                                        return "Friulian";
                                                    }
                                                    if (k.a(str, "gaa")) {
                                                        return "Ga";
                                                    }
                                                    if (k.a(str, "gay")) {
                                                        return "Gayo";
                                                    }
                                                    if (k.a(str, "gba")) {
                                                        return "Gbaya";
                                                    }
                                                    if (k.a(str, "gem (r)")) {
                                                        return "Germanic";
                                                    }
                                                    if (k.a(str, "geo (b)") ? true : k.a(str, "ka") ? true : k.a(str, "kat (t)")) {
                                                        return "Georgian";
                                                    }
                                                    if (k.a(str, "gez")) {
                                                        return "Geez";
                                                    }
                                                    if (k.a(str, "gil")) {
                                                        return "Gilbertese";
                                                    }
                                                    if (k.a(str, "gla") ? true : k.a(str, "gd")) {
                                                        return "Scottish Gaelic";
                                                    }
                                                    if (k.a(str, "gle") ? true : k.a(str, "ga")) {
                                                        return "Irish";
                                                    }
                                                    if (k.a(str, "glg") ? true : k.a(str, "gl")) {
                                                        return "Galician";
                                                    }
                                                    if (k.a(str, "glv") ? true : k.a(str, "gv")) {
                                                        return "Manx";
                                                    }
                                                    if (k.a(str, "gmh")) {
                                                        return "Middle High German";
                                                    }
                                                    if (k.a(str, "goh")) {
                                                        return "Old High German ";
                                                    }
                                                    if (k.a(str, "gon")) {
                                                        return "Gondi";
                                                    }
                                                    if (k.a(str, "gor")) {
                                                        return "Gorontalo";
                                                    }
                                                    if (k.a(str, "got")) {
                                                        return "Gothic";
                                                    }
                                                    if (k.a(str, "grb")) {
                                                        return "Grebo";
                                                    }
                                                    if (k.a(str, "grc")) {
                                                        return "Ancient Greek (to 1453)";
                                                    }
                                                    if (!k.a(str, "gre (b)")) {
                                                        if (k.a(str, "grn") ? true : k.a(str, "gn")) {
                                                            return "Guarani";
                                                        }
                                                        if (k.a(str, "gsw")) {
                                                            return "Swiss German";
                                                        }
                                                        if (k.a(str, "guj") ? true : k.a(str, "gu")) {
                                                            return "Gujarati";
                                                        }
                                                        if (k.a(str, "gwi")) {
                                                            return "Gwichʼin";
                                                        }
                                                        if (k.a(str, "hai")) {
                                                            return "Haida";
                                                        }
                                                        if (k.a(str, "hat") ? true : k.a(str, "ht")) {
                                                            return "Haitian";
                                                        }
                                                        if (k.a(str, "hau") ? true : k.a(str, "ha")) {
                                                            return "Hausa";
                                                        }
                                                        if (k.a(str, "haw")) {
                                                            return "Hawaiian";
                                                        }
                                                        if (k.a(str, "her") ? true : k.a(str, "hz")) {
                                                            return "Herero";
                                                        }
                                                        if (k.a(str, "hil")) {
                                                            return "Hiligaynon";
                                                        }
                                                        if (k.a(str, "him (c)")) {
                                                            return "Himachali";
                                                        }
                                                        if (k.a(str, "hit")) {
                                                            return "Hittite";
                                                        }
                                                        if (k.a(str, "hmn")) {
                                                            return "Hmong";
                                                        }
                                                        if (k.a(str, "hmo") ? true : k.a(str, "ho")) {
                                                            return "Hiri Motu";
                                                        }
                                                        str5 = "Croatian";
                                                        if (!(k.a(str, "hrv (t)") ? true : k.a(str, "hr"))) {
                                                            if (k.a(str, "hsb")) {
                                                                return "Upper Sorbian";
                                                            }
                                                            if (k.a(str, "hun") ? true : k.a(str, "hu")) {
                                                                return "Hungarian";
                                                            }
                                                            if (k.a(str, "hup")) {
                                                                return "Hupa";
                                                            }
                                                            if (k.a(str, "iba")) {
                                                                return "Iban";
                                                            }
                                                            if (k.a(str, "ibo") ? true : k.a(str, "ig")) {
                                                                return "Igbo";
                                                            }
                                                            int iHashCode2 = str.hashCode();
                                                            if ((iHashCode2 == 3370 ? !str.equals("is") : iHashCode2 == 1627162394 ? !str.equals("ice (b)") : !(iHashCode2 == 2091694015 && str.equals("isl (t)"))) ? k.a(str, "isl") : true) {
                                                                return "Icelandic";
                                                            }
                                                            if (k.a(str, "ido") ? true : k.a(str, "io")) {
                                                                return "Ido";
                                                            }
                                                            if (k.a(str, "iii") ? true : k.a(str, "ii")) {
                                                                return "Sichuan Yi";
                                                            }
                                                            if (k.a(str, "ijo (c)")) {
                                                                return "Ijo languages";
                                                            }
                                                            if (k.a(str, "iku") ? true : k.a(str, "iu")) {
                                                                return "Inuktitut";
                                                            }
                                                            if (k.a(str, "ile") ? true : k.a(str, "ie")) {
                                                                return "Interlingue";
                                                            }
                                                            if (k.a(str, "ilo")) {
                                                                return "Iloko";
                                                            }
                                                            if (k.a(str, "ina") ? true : k.a(str, "ia")) {
                                                                return "Interlingua ";
                                                            }
                                                            if (k.a(str, "inc (r)")) {
                                                                return "Indic ";
                                                            }
                                                            if (k.a(str, "ind") ? true : k.a(str, "id")) {
                                                                return "Indonesian";
                                                            }
                                                            if (k.a(str, "ine (r)")) {
                                                                return "Indo-European";
                                                            }
                                                            if (k.a(str, "inh")) {
                                                                return "Ingush";
                                                            }
                                                            if (k.a(str, "ipk") ? true : k.a(str, "ik")) {
                                                                return "Inupiaq";
                                                            }
                                                            if (k.a(str, "ira (r)")) {
                                                                return "Iranian (Other)";
                                                            }
                                                            if (k.a(str, "iro (g)")) {
                                                                return "Iroquoian languages";
                                                            }
                                                            if (k.a(str, "jav") ? true : k.a(str, "jv")) {
                                                                return "Javanese";
                                                            }
                                                            if (k.a(str, "jbo")) {
                                                                return "Lojban";
                                                            }
                                                            if (k.a(str, "jpr")) {
                                                                return "Judeo-Persian";
                                                            }
                                                            if (k.a(str, "jrb")) {
                                                                return "Judeo-Arabic";
                                                            }
                                                            if (k.a(str, "kaa")) {
                                                                return "Kara-Kalpak";
                                                            }
                                                            if (k.a(str, "kab")) {
                                                                return "Kabyle";
                                                            }
                                                            if (k.a(str, "kac")) {
                                                                return "Kachin";
                                                            }
                                                            if (k.a(str, "kal") ? true : k.a(str, "kl")) {
                                                                return "Kalaallisut";
                                                            }
                                                            if (k.a(str, "kam")) {
                                                                return "Kamba (Kenya)";
                                                            }
                                                            if (k.a(str, "kan") ? true : k.a(str, "kn")) {
                                                                return "Kannada";
                                                            }
                                                            if (k.a(str, "kar (c)")) {
                                                                return "Karen languages";
                                                            }
                                                            if (k.a(str, "kas") ? true : k.a(str, "ks")) {
                                                                return "Kashmiri";
                                                            }
                                                            if (k.a(str, "kau") ? true : k.a(str, "kr")) {
                                                                return "Kanuri";
                                                            }
                                                            if (k.a(str, "kaw")) {
                                                                return "Kawi";
                                                            }
                                                            if (k.a(str, "kaz") ? true : k.a(str, "kk")) {
                                                                return "Kazakh";
                                                            }
                                                            if (k.a(str, "kbd")) {
                                                                return "Kabardian";
                                                            }
                                                            if (k.a(str, "kha")) {
                                                                return "Khasi";
                                                            }
                                                            if (k.a(str, "khi (r)")) {
                                                                return "Khoisan (Other)";
                                                            }
                                                            if (k.a(str, "khm") ? true : k.a(str, "km")) {
                                                                return "Central Khmer";
                                                            }
                                                            if (k.a(str, "kho")) {
                                                                return "Khotanese";
                                                            }
                                                            if (k.a(str, "kik") ? true : k.a(str, "ki")) {
                                                                return "Kikuyu";
                                                            }
                                                            if (k.a(str, "kin") ? true : k.a(str, "rw")) {
                                                                return "Kinyarwanda";
                                                            }
                                                            if (k.a(str, "kir") ? true : k.a(str, "ky")) {
                                                                return "Kirghiz";
                                                            }
                                                            if (k.a(str, "kmb")) {
                                                                return "Kimbundu";
                                                            }
                                                            if (k.a(str, "kok")) {
                                                                return "Konkani (macrolanguage)";
                                                            }
                                                            if (k.a(str, "kom") ? true : k.a(str, "kv")) {
                                                                return "Komi";
                                                            }
                                                            if (k.a(str, "kon") ? true : k.a(str, "kg")) {
                                                                return "Kongo";
                                                            }
                                                            if (k.a(str, "kor") ? true : k.a(str, "ko")) {
                                                                return "Korean";
                                                            }
                                                            if (k.a(str, "kos")) {
                                                                return "Kosraean";
                                                            }
                                                            if (k.a(str, "kpe")) {
                                                                return "Kpelle";
                                                            }
                                                            if (k.a(str, "krc")) {
                                                                return "Karachay-Balkar";
                                                            }
                                                            if (k.a(str, "krl")) {
                                                                return "Karelian";
                                                            }
                                                            if (k.a(str, "kro (c)")) {
                                                                return "Kru languages";
                                                            }
                                                            if (k.a(str, "kru")) {
                                                                return "Kurukh";
                                                            }
                                                            if (k.a(str, "kua") ? true : k.a(str, "kj")) {
                                                                return "Kuanyama";
                                                            }
                                                            if (k.a(str, "kum")) {
                                                                return "Kumyk";
                                                            }
                                                            if (k.a(str, "kur") ? true : k.a(str, "ku")) {
                                                                return "Kurdish";
                                                            }
                                                            if (k.a(str, "kut")) {
                                                                return "Kutenai";
                                                            }
                                                            if (k.a(str, "lad")) {
                                                                return "Ladino";
                                                            }
                                                            if (k.a(str, "lah")) {
                                                                return "Lahnda";
                                                            }
                                                            if (k.a(str, "lam")) {
                                                                return "Lamba";
                                                            }
                                                            if (k.a(str, "lao") ? true : k.a(str, "lo")) {
                                                                return "Lao";
                                                            }
                                                            if (k.a(str, "lat") ? true : k.a(str, "la")) {
                                                                return "Latin";
                                                            }
                                                            if (k.a(str, "lav") ? true : k.a(str, "lv")) {
                                                                return "Latvian";
                                                            }
                                                            if (k.a(str, "lez")) {
                                                                return "Lezghian";
                                                            }
                                                            if (k.a(str, "lim") ? true : k.a(str, "li")) {
                                                                return "Limburgan";
                                                            }
                                                            if (k.a(str, "lin") ? true : k.a(str, "ln")) {
                                                                return "Lingala";
                                                            }
                                                            if (k.a(str, "lit") ? true : k.a(str, "lt")) {
                                                                return "Lithuanian";
                                                            }
                                                            if (k.a(str, "lol")) {
                                                                return "Mongo";
                                                            }
                                                            if (k.a(str, "loz")) {
                                                                return "Lozi";
                                                            }
                                                            if (k.a(str, "ltz") ? true : k.a(str, "lb")) {
                                                                return "Luxembourgish";
                                                            }
                                                            if (k.a(str, "lua")) {
                                                                return "Luba-Lulua";
                                                            }
                                                            if (k.a(str, "lub") ? true : k.a(str, "lu")) {
                                                                return "Luba-Katanga";
                                                            }
                                                            if (k.a(str, "lug") ? true : k.a(str, "lg")) {
                                                                return "Ganda";
                                                            }
                                                            if (k.a(str, "lui")) {
                                                                return "Luiseno";
                                                            }
                                                            if (k.a(str, "lun")) {
                                                                return "Lunda";
                                                            }
                                                            if (k.a(str, "luo")) {
                                                                return "Luo (Kenya and Tanzania)";
                                                            }
                                                            if (k.a(str, "lus")) {
                                                                return "Lushai";
                                                            }
                                                            if (!(k.a(str, "mac (b)") ? true : k.a(str, "mk"))) {
                                                                if (k.a(str, "mad")) {
                                                                    return "Madurese";
                                                                }
                                                                if (k.a(str, "mag")) {
                                                                    return "Magahi";
                                                                }
                                                                if (k.a(str, "mah") ? true : k.a(str, "mh")) {
                                                                    return "Marshallese";
                                                                }
                                                                if (k.a(str, "mai")) {
                                                                    return "Maithili";
                                                                }
                                                                if (k.a(str, "mak")) {
                                                                    return "Makasar";
                                                                }
                                                                if (k.a(str, "mal") ? true : k.a(str, "ml")) {
                                                                    return "Malayalam";
                                                                }
                                                                if (k.a(str, "man")) {
                                                                    return "Mandingo";
                                                                }
                                                                if (!(k.a(str, "mao (b)") ? true : k.a(str, "mi"))) {
                                                                    if (k.a(str, "map (r)")) {
                                                                        return "Austronesian (Other)";
                                                                    }
                                                                    if (k.a(str, "mar") ? true : k.a(str, "mr")) {
                                                                        return "Marathi";
                                                                    }
                                                                    if (k.a(str, "mas")) {
                                                                        return "Masai";
                                                                    }
                                                                    if (!k.a(str, "may (b)")) {
                                                                        if (k.a(str, "mdf")) {
                                                                            return "Moksha";
                                                                        }
                                                                        if (k.a(str, "mdr")) {
                                                                            return "Mandar";
                                                                        }
                                                                        if (k.a(str, "men")) {
                                                                            return "Mende (Sierra Leone)";
                                                                        }
                                                                        if (k.a(str, "mga")) {
                                                                            return "Middle Irish (900-1200)";
                                                                        }
                                                                        if (k.a(str, "mic")) {
                                                                            return "Mi'kmaq";
                                                                        }
                                                                        if (k.a(str, "min")) {
                                                                            return "Minangkabau";
                                                                        }
                                                                        if (k.a(str, "mis")) {
                                                                            return "Uncoded languages";
                                                                        }
                                                                        if (!k.a(str, "mkd (t)")) {
                                                                            if (k.a(str, "mkh (r)")) {
                                                                                return "Mon-Khmer (Other)";
                                                                            }
                                                                            if (k.a(str, "mlg") ? true : k.a(str, "mg")) {
                                                                                return "Malagasy";
                                                                            }
                                                                            if (k.a(str, "mlt") ? true : k.a(str, "mt")) {
                                                                                return "Maltese";
                                                                            }
                                                                            if (k.a(str, "mnc")) {
                                                                                return "Manchu";
                                                                            }
                                                                            if (k.a(str, "mni")) {
                                                                                return "Manipuri";
                                                                            }
                                                                            if (k.a(str, "mno (g)")) {
                                                                                return "Manobo languages";
                                                                            }
                                                                            if (k.a(str, "moh")) {
                                                                                return "Mohawk";
                                                                            }
                                                                            if (k.a(str, "mol") ? true : k.a(str, "mo")) {
                                                                                return "Moldavian";
                                                                            }
                                                                            if (k.a(str, "mon") ? true : k.a(str, "mn")) {
                                                                                return "Mongolian";
                                                                            }
                                                                            if (k.a(str, "mos")) {
                                                                                return "Mossi";
                                                                            }
                                                                            if (!k.a(str, "mri (t)")) {
                                                                                if (!k.a(str, "msa (t)")) {
                                                                                    if (k.a(str, "mul")) {
                                                                                        return "Multiple languages";
                                                                                    }
                                                                                    if (k.a(str, "mun (g)")) {
                                                                                        return "Munda languages";
                                                                                    }
                                                                                    if (k.a(str, "mus")) {
                                                                                        return "Creek";
                                                                                    }
                                                                                    if (k.a(str, "mwl")) {
                                                                                        return "Mirandese";
                                                                                    }
                                                                                    if (k.a(str, "mwr")) {
                                                                                        return "Marwari";
                                                                                    }
                                                                                    if (!k.a(str, "mya (t)")) {
                                                                                        if (k.a(str, "myn (g)")) {
                                                                                            return "Mayan languages";
                                                                                        }
                                                                                        if (k.a(str, "myv")) {
                                                                                            return "Erzya";
                                                                                        }
                                                                                        if (k.a(str, "nah (c)")) {
                                                                                            return "Nahuatl languages";
                                                                                        }
                                                                                        if (k.a(str, "nai (r)")) {
                                                                                            return "North American Indian";
                                                                                        }
                                                                                        if (k.a(str, "nap")) {
                                                                                            return "Neapolitan";
                                                                                        }
                                                                                        if (k.a(str, "nau") ? true : k.a(str, "na")) {
                                                                                            return "Nauru";
                                                                                        }
                                                                                        if (k.a(str, "nav") ? true : k.a(str, "nv")) {
                                                                                            return "Navajo";
                                                                                        }
                                                                                        if (k.a(str, "nbl") ? true : k.a(str, "nr")) {
                                                                                            return "South Ndebele";
                                                                                        }
                                                                                        if (k.a(str, "nde") ? true : k.a(str, "nd")) {
                                                                                            return "North Ndebele";
                                                                                        }
                                                                                        if (k.a(str, "ndo") ? true : k.a(str, "ng")) {
                                                                                            return "Ndonga";
                                                                                        }
                                                                                        if (k.a(str, "nds")) {
                                                                                            return "Low German";
                                                                                        }
                                                                                        if (k.a(str, "nep") ? true : k.a(str, "ne")) {
                                                                                            return "Nepali";
                                                                                        }
                                                                                        if (k.a(str, "new")) {
                                                                                            return "Newari";
                                                                                        }
                                                                                        if (k.a(str, "nia")) {
                                                                                            return "Nias";
                                                                                        }
                                                                                        if (k.a(str, "nic (r)")) {
                                                                                            return "Niger-Kordofanian";
                                                                                        }
                                                                                        if (k.a(str, "niu")) {
                                                                                            return "Niuean";
                                                                                        }
                                                                                        if (!k.a(str, "nld (t)")) {
                                                                                            if (k.a(str, "nno") ? true : k.a(str, "nn")) {
                                                                                                return "Norwegian Nynorsk";
                                                                                            }
                                                                                            if (k.a(str, "nob") ? true : k.a(str, "nb")) {
                                                                                                return "Norwegian Bokmål";
                                                                                            }
                                                                                            if (k.a(str, "nog")) {
                                                                                                return "Nogai";
                                                                                            }
                                                                                            if (k.a(str, "non")) {
                                                                                                return "Old Norse";
                                                                                            }
                                                                                            if (k.a(str, "nor") ? true : k.a(str, "no")) {
                                                                                                return "Norwegian";
                                                                                            }
                                                                                            if (k.a(str, "nqo")) {
                                                                                                return "N'Ko";
                                                                                            }
                                                                                            if (k.a(str, "nso")) {
                                                                                                return "Pedi";
                                                                                            }
                                                                                            if (k.a(str, "nub (g)")) {
                                                                                                return "Nubian languages";
                                                                                            }
                                                                                            if (k.a(str, "nwc")) {
                                                                                                return "Classical Newari";
                                                                                            }
                                                                                            if (k.a(str, "nya") ? true : k.a(str, "ny")) {
                                                                                                return "Nyanja";
                                                                                            }
                                                                                            if (k.a(str, "nym")) {
                                                                                                return "Nyamwezi";
                                                                                            }
                                                                                            if (k.a(str, "nyn")) {
                                                                                                return "Nyankole";
                                                                                            }
                                                                                            if (k.a(str, "nyo")) {
                                                                                                return "Nyoro";
                                                                                            }
                                                                                            if (k.a(str, "nzi")) {
                                                                                                return "Nzima";
                                                                                            }
                                                                                            if (k.a(str, "oci") ? true : k.a(str, "oc")) {
                                                                                                return "Occitan ";
                                                                                            }
                                                                                            if (k.a(str, "oji") ? true : k.a(str, "oj")) {
                                                                                                return "Ojibwa";
                                                                                            }
                                                                                            if (k.a(str, "ori") ? true : k.a(str, "or")) {
                                                                                                return "Oriya";
                                                                                            }
                                                                                            if (k.a(str, "orm") ? true : k.a(str, "om")) {
                                                                                                return "Oromo";
                                                                                            }
                                                                                            if (k.a(str, "osa")) {
                                                                                                return "Osage";
                                                                                            }
                                                                                            if (k.a(str, "oss") ? true : k.a(str, "os")) {
                                                                                                return "Ossetian";
                                                                                            }
                                                                                            if (k.a(str, "ota")) {
                                                                                                return "Ottoman Turkish (1500-1928)";
                                                                                            }
                                                                                            if (k.a(str, "oto (g)")) {
                                                                                                return "Otomian languages";
                                                                                            }
                                                                                            if (k.a(str, "paa (r)")) {
                                                                                                return "Papuan (Other)";
                                                                                            }
                                                                                            if (k.a(str, "pag")) {
                                                                                                return "Pangasinan";
                                                                                            }
                                                                                            if (k.a(str, "pal")) {
                                                                                                return "Pahlavi";
                                                                                            }
                                                                                            if (k.a(str, "pam")) {
                                                                                                return "Pampanga";
                                                                                            }
                                                                                            if (k.a(str, "pan") ? true : k.a(str, "pa")) {
                                                                                                return "Panjabi";
                                                                                            }
                                                                                            if (k.a(str, "pap")) {
                                                                                                return "Papiamento";
                                                                                            }
                                                                                            if (k.a(str, "pau")) {
                                                                                                return "Palauan";
                                                                                            }
                                                                                            if (k.a(str, "peo")) {
                                                                                                return "Old Persian (ca. 600-400 B.C.)";
                                                                                            }
                                                                                            if (!k.a(str, "per (b)")) {
                                                                                                if (k.a(str, "phi (r)")) {
                                                                                                    return "Philippine (Other)";
                                                                                                }
                                                                                                if (k.a(str, "phn")) {
                                                                                                    return "Phoenician";
                                                                                                }
                                                                                                if (k.a(str, "pli") ? true : k.a(str, "pi")) {
                                                                                                    return "Pali";
                                                                                                }
                                                                                                if (k.a(str, "pol") ? true : k.a(str, "pl")) {
                                                                                                    return "Polish";
                                                                                                }
                                                                                                if (k.a(str, "pon")) {
                                                                                                    return "Pohnpeian";
                                                                                                }
                                                                                                if (k.a(str, "pra (g)")) {
                                                                                                    return "Prakrit languages";
                                                                                                }
                                                                                                if (k.a(str, "pro")) {
                                                                                                    return "Old Provençal (to 1500)";
                                                                                                }
                                                                                                if (k.a(str, "pus") ? true : k.a(str, "ps")) {
                                                                                                    return "Pushto";
                                                                                                }
                                                                                                if (k.a(str, "qaa-qtz")) {
                                                                                                    return "Reserved for local use";
                                                                                                }
                                                                                                if (k.a(str, "que") ? true : k.a(str, "qu")) {
                                                                                                    return "Quechua";
                                                                                                }
                                                                                                if (k.a(str, "raj")) {
                                                                                                    return "Rajasthani";
                                                                                                }
                                                                                                if (k.a(str, "rap")) {
                                                                                                    return "Rapanui";
                                                                                                }
                                                                                                if (k.a(str, "rar")) {
                                                                                                    return "Rarotongan";
                                                                                                }
                                                                                                if (k.a(str, "roa (r)")) {
                                                                                                    return "Romance (Other)";
                                                                                                }
                                                                                                if (k.a(str, "roh") ? true : k.a(str, "rm")) {
                                                                                                    return "Romansh";
                                                                                                }
                                                                                                if (k.a(str, "rom")) {
                                                                                                    return "Romany";
                                                                                                }
                                                                                                str2 = "Romanian";
                                                                                                if (!(k.a(str, "ron (t)") ? true : k.a(str, "ro")) && !k.a(str, "rum (b)")) {
                                                                                                    if (k.a(str, "run") ? true : k.a(str, "rn")) {
                                                                                                        return "Rundi";
                                                                                                    }
                                                                                                    if (k.a(str, "rup")) {
                                                                                                        return "Macedo Romanian";
                                                                                                    }
                                                                                                    if (k.a(str, "rus") ? true : k.a(str, "ru")) {
                                                                                                        return "Russian";
                                                                                                    }
                                                                                                    if (k.a(str, "sad")) {
                                                                                                        return "Sandawe";
                                                                                                    }
                                                                                                    if (k.a(str, "sag") ? true : k.a(str, "sg")) {
                                                                                                        return "Sango";
                                                                                                    }
                                                                                                    if (k.a(str, "sah")) {
                                                                                                        return "Yakut";
                                                                                                    }
                                                                                                    if (k.a(str, "sai (r)")) {
                                                                                                        return "South American Indian (Other)";
                                                                                                    }
                                                                                                    if (k.a(str, "sal (g)")) {
                                                                                                        return "Salishan languages";
                                                                                                    }
                                                                                                    if (k.a(str, "sam")) {
                                                                                                        return "Samaritan Aramaic";
                                                                                                    }
                                                                                                    if (k.a(str, "san") ? true : k.a(str, "sa")) {
                                                                                                        return "Sanskrit";
                                                                                                    }
                                                                                                    if (k.a(str, "sas")) {
                                                                                                        return "Sasak";
                                                                                                    }
                                                                                                    if (k.a(str, "sat")) {
                                                                                                        return "Santali";
                                                                                                    }
                                                                                                    str2 = "Serbian";
                                                                                                    if (!(k.a(str, "scc (b)(d)") ? true : k.a(str, "sr"))) {
                                                                                                        if (k.a(str, "scn")) {
                                                                                                            return "Sicilian";
                                                                                                        }
                                                                                                        if (k.a(str, "sco")) {
                                                                                                            return "Scots";
                                                                                                        }
                                                                                                        if (!k.a(str, "scr (b)(d)")) {
                                                                                                            if (k.a(str, "sel")) {
                                                                                                                return "Selkup";
                                                                                                            }
                                                                                                            if (k.a(str, "sem (r)")) {
                                                                                                                return "Semitic (Other)";
                                                                                                            }
                                                                                                            if (k.a(str, "sga")) {
                                                                                                                return "Old Irish (to 900)";
                                                                                                            }
                                                                                                            if (k.a(str, "sgn (g)")) {
                                                                                                                return "Sign Languages";
                                                                                                            }
                                                                                                            if (k.a(str, "shn")) {
                                                                                                                return "Shan";
                                                                                                            }
                                                                                                            if (k.a(str, "sid")) {
                                                                                                                return "Sidamo";
                                                                                                            }
                                                                                                            if (k.a(str, "sin") ? true : k.a(str, "si")) {
                                                                                                                return "Sinhala";
                                                                                                            }
                                                                                                            if (k.a(str, "sio (g)")) {
                                                                                                                return "Siouan languages";
                                                                                                            }
                                                                                                            if (k.a(str, "sit (r)")) {
                                                                                                                return "Sino-Tibetan (Other)";
                                                                                                            }
                                                                                                            if (k.a(str, "sla (r)")) {
                                                                                                                return "Slavic (Other)";
                                                                                                            }
                                                                                                            str3 = "Slovak";
                                                                                                            if (!(k.a(str, "slk (t)") ? true : k.a(str, "sk")) && !k.a(str, "slo (b)")) {
                                                                                                                if (k.a(str, "slv") ? true : k.a(str, "sl")) {
                                                                                                                    return "Slovenian";
                                                                                                                }
                                                                                                                if (k.a(str, "sma")) {
                                                                                                                    return "Southern Sami";
                                                                                                                }
                                                                                                                if (k.a(str, "sme") ? true : k.a(str, "se")) {
                                                                                                                    return "Northern Sami";
                                                                                                                }
                                                                                                                if (k.a(str, "smi (r)")) {
                                                                                                                    return "Sami languages (Other)";
                                                                                                                }
                                                                                                                if (k.a(str, "smj")) {
                                                                                                                    return "Lule Sami";
                                                                                                                }
                                                                                                                if (k.a(str, "smn")) {
                                                                                                                    return "Inari Sami";
                                                                                                                }
                                                                                                                if (k.a(str, "smo") ? true : k.a(str, "sm")) {
                                                                                                                    return "Samoan";
                                                                                                                }
                                                                                                                if (k.a(str, "sms")) {
                                                                                                                    return "Skolt Sami";
                                                                                                                }
                                                                                                                if (k.a(str, "sna") ? true : k.a(str, "sn")) {
                                                                                                                    return "Shona";
                                                                                                                }
                                                                                                                if (k.a(str, "snd") ? true : k.a(str, "sd")) {
                                                                                                                    return "Sindhi";
                                                                                                                }
                                                                                                                if (k.a(str, "snk")) {
                                                                                                                    return "Soninke";
                                                                                                                }
                                                                                                                if (k.a(str, "sog")) {
                                                                                                                    return "Sogdian";
                                                                                                                }
                                                                                                                if (k.a(str, "som") ? true : k.a(str, "so")) {
                                                                                                                    return "Somali";
                                                                                                                }
                                                                                                                if (k.a(str, "son (c)")) {
                                                                                                                    return "Songhai languages";
                                                                                                                }
                                                                                                                if (k.a(str, "sot") ? true : k.a(str, "st")) {
                                                                                                                    return "Southern Sotho";
                                                                                                                }
                                                                                                                if (!k.a(str, "sqi (t)")) {
                                                                                                                    if (k.a(str, "srd") ? true : k.a(str, "sc")) {
                                                                                                                        return "Sardinian";
                                                                                                                    }
                                                                                                                    if (k.a(str, "srn")) {
                                                                                                                        return "Sranan Tongo";
                                                                                                                    }
                                                                                                                    if (!k.a(str, "srp (t)")) {
                                                                                                                        if (k.a(str, "srr")) {
                                                                                                                            return "Serer";
                                                                                                                        }
                                                                                                                        if (k.a(str, "ssa (r)")) {
                                                                                                                            return "Nilo-Saharan (Other)";
                                                                                                                        }
                                                                                                                        if (k.a(str, "ssw") ? true : k.a(str, "ss")) {
                                                                                                                            return "Swati";
                                                                                                                        }
                                                                                                                        if (k.a(str, "suk")) {
                                                                                                                            return "Sukuma";
                                                                                                                        }
                                                                                                                        if (k.a(str, "sun") ? true : k.a(str, "su")) {
                                                                                                                            return "Sundanese";
                                                                                                                        }
                                                                                                                        if (k.a(str, "sus")) {
                                                                                                                            return "Susu";
                                                                                                                        }
                                                                                                                        if (k.a(str, "sux")) {
                                                                                                                            return "Sumerian";
                                                                                                                        }
                                                                                                                        if (k.a(str, "swa") ? true : k.a(str, "sw")) {
                                                                                                                            return "Swahili (macrolanguage)";
                                                                                                                        }
                                                                                                                        if (k.a(str, "swe") ? true : k.a(str, "sv")) {
                                                                                                                            return "Swedish";
                                                                                                                        }
                                                                                                                        if (k.a(str, "syc")) {
                                                                                                                            return "Classical Syriac";
                                                                                                                        }
                                                                                                                        if (k.a(str, "syr")) {
                                                                                                                            return "Syriac";
                                                                                                                        }
                                                                                                                        if (k.a(str, "tah") ? true : k.a(str, "ty")) {
                                                                                                                            return "Tahitian";
                                                                                                                        }
                                                                                                                        if (k.a(str, "tai (r)")) {
                                                                                                                            return "Tai (Other)";
                                                                                                                        }
                                                                                                                        if (k.a(str, "tam") ? true : k.a(str, "ta")) {
                                                                                                                            return "Tamil";
                                                                                                                        }
                                                                                                                        if (k.a(str, "tat") ? true : k.a(str, "tt")) {
                                                                                                                            return "Tatar";
                                                                                                                        }
                                                                                                                        if (k.a(str, "tel") ? true : k.a(str, "te")) {
                                                                                                                            return "Telugu";
                                                                                                                        }
                                                                                                                        if (k.a(str, "tem")) {
                                                                                                                            return "Timne";
                                                                                                                        }
                                                                                                                        if (k.a(str, "ter")) {
                                                                                                                            return "Tereno";
                                                                                                                        }
                                                                                                                        if (k.a(str, "tet")) {
                                                                                                                            return "Tetum";
                                                                                                                        }
                                                                                                                        if (k.a(str, "tgk") ? true : k.a(str, "tg")) {
                                                                                                                            return "Tajik";
                                                                                                                        }
                                                                                                                        if (k.a(str, "tgl") ? true : k.a(str, "tl")) {
                                                                                                                            return "Tagalog";
                                                                                                                        }
                                                                                                                        if (k.a(str, "tha") ? true : k.a(str, "th")) {
                                                                                                                            return "Thai";
                                                                                                                        }
                                                                                                                        if (!k.a(str, "tib (b)")) {
                                                                                                                            if (k.a(str, "tig")) {
                                                                                                                                return "Tigre";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tir") ? true : k.a(str, "ti")) {
                                                                                                                                return "Tigrinya";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tiv")) {
                                                                                                                                return "Tiv";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tkl")) {
                                                                                                                                return "Tokelau";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tlh")) {
                                                                                                                                return "Klingon";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tli")) {
                                                                                                                                return "Tlingit";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tmh")) {
                                                                                                                                return "Tamashek";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tog")) {
                                                                                                                                return "Tonga (Nyasa)";
                                                                                                                            }
                                                                                                                            if (k.a(str, "ton") ? true : k.a(str, "to")) {
                                                                                                                                return "Tonga (Tonga Islands)";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tpi")) {
                                                                                                                                return "Tok Pisin";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tsi")) {
                                                                                                                                return "Tsimshian";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tsn") ? true : k.a(str, "tn")) {
                                                                                                                                return "Tswana";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tso") ? true : k.a(str, "ts")) {
                                                                                                                                return "Tsonga";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tuk") ? true : k.a(str, "tk")) {
                                                                                                                                return "Turkmen";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tum")) {
                                                                                                                                return "Tumbuka";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tup (g)")) {
                                                                                                                                return "Tupi languages";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tur") ? true : k.a(str, "tr")) {
                                                                                                                                return "Turkish";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tut (r)")) {
                                                                                                                                return "Altaic (Other)";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tvl")) {
                                                                                                                                return "Tuvalu";
                                                                                                                            }
                                                                                                                            if (k.a(str, "twi") ? true : k.a(str, "tw")) {
                                                                                                                                return "Twi";
                                                                                                                            }
                                                                                                                            if (k.a(str, "tyv")) {
                                                                                                                                return "Tuvinian";
                                                                                                                            }
                                                                                                                            if (k.a(str, "udm")) {
                                                                                                                                return "Udmurt";
                                                                                                                            }
                                                                                                                            if (k.a(str, "uga")) {
                                                                                                                                return "Ugaritic";
                                                                                                                            }
                                                                                                                            if (k.a(str, "uig") ? true : k.a(str, "ug")) {
                                                                                                                                return "Uighur";
                                                                                                                            }
                                                                                                                            if (k.a(str, "ukr") ? true : k.a(str, "uk")) {
                                                                                                                                return "Ukrainian";
                                                                                                                            }
                                                                                                                            if (k.a(str, "umb")) {
                                                                                                                                return "Umbundu";
                                                                                                                            }
                                                                                                                            if (k.a(str, "und")) {
                                                                                                                                return "Undetermined";
                                                                                                                            }
                                                                                                                            if (k.a(str, "urd") ? true : k.a(str, "ur")) {
                                                                                                                                return "Urdu";
                                                                                                                            }
                                                                                                                            if (k.a(str, "uzb") ? true : k.a(str, "uz")) {
                                                                                                                                return "Uzbek";
                                                                                                                            }
                                                                                                                            if (k.a(str, "vai")) {
                                                                                                                                return "Vai";
                                                                                                                            }
                                                                                                                            if (k.a(str, "ven") ? true : k.a(str, "ve")) {
                                                                                                                                return "Venda";
                                                                                                                            }
                                                                                                                            if (k.a(str, "vie") ? true : k.a(str, "vi")) {
                                                                                                                                return "Vietnamese";
                                                                                                                            }
                                                                                                                            if (k.a(str, "vol") ? true : k.a(str, "vo")) {
                                                                                                                                return "Volapük";
                                                                                                                            }
                                                                                                                            if (k.a(str, "vot")) {
                                                                                                                                return "Votic";
                                                                                                                            }
                                                                                                                            if (k.a(str, "wak (g)")) {
                                                                                                                                return "Wakashan languages";
                                                                                                                            }
                                                                                                                            if (k.a(str, "wal")) {
                                                                                                                                return "Wolaytta";
                                                                                                                            }
                                                                                                                            if (k.a(str, "war")) {
                                                                                                                                return "Waray (Philippines)";
                                                                                                                            }
                                                                                                                            if (k.a(str, "was")) {
                                                                                                                                return "Washo";
                                                                                                                            }
                                                                                                                            if (!k.a(str, "wel (b)")) {
                                                                                                                                if (k.a(str, "wen (g)")) {
                                                                                                                                    return "Sorbian languages";
                                                                                                                                }
                                                                                                                                if (k.a(str, "wln") ? true : k.a(str, "wa")) {
                                                                                                                                    return "Walloon";
                                                                                                                                }
                                                                                                                                if (k.a(str, "wol") ? true : k.a(str, "wo")) {
                                                                                                                                    return "Wolof";
                                                                                                                                }
                                                                                                                                if (k.a(str, "xal")) {
                                                                                                                                    return "Kalmyk";
                                                                                                                                }
                                                                                                                                if (k.a(str, "xho") ? true : k.a(str, "xh")) {
                                                                                                                                    return "Xhosa";
                                                                                                                                }
                                                                                                                                if (k.a(str, "yao")) {
                                                                                                                                    return "Yao";
                                                                                                                                }
                                                                                                                                if (k.a(str, "yap")) {
                                                                                                                                    return "Yapese";
                                                                                                                                }
                                                                                                                                if (k.a(str, "yid") ? true : k.a(str, "yi")) {
                                                                                                                                    return "Yiddish";
                                                                                                                                }
                                                                                                                                if (k.a(str, "yor") ? true : k.a(str, "yo")) {
                                                                                                                                    return "Yoruba";
                                                                                                                                }
                                                                                                                                if (k.a(str, "ypk (g)")) {
                                                                                                                                    return "Yupik languages";
                                                                                                                                }
                                                                                                                                if (k.a(str, "zap")) {
                                                                                                                                    return "Zapotec";
                                                                                                                                }
                                                                                                                                if (k.a(str, "zbl")) {
                                                                                                                                    return "Blissymbols";
                                                                                                                                }
                                                                                                                                if (k.a(str, "zen")) {
                                                                                                                                    return "Zenaga";
                                                                                                                                }
                                                                                                                                if (k.a(str, "zha") ? true : k.a(str, "za")) {
                                                                                                                                    return "Zhuang";
                                                                                                                                }
                                                                                                                                if (k.a(str, "znd (c)")) {
                                                                                                                                    return "Zande languages";
                                                                                                                                }
                                                                                                                                if (k.a(str, "zul") ? true : k.a(str, "zu")) {
                                                                                                                                    return "Zulu";
                                                                                                                                }
                                                                                                                                if (k.a(str, "zun")) {
                                                                                                                                    return "Zuni";
                                                                                                                                }
                                                                                                                                if (k.a(str, "zxx")) {
                                                                                                                                    return "No linguistic content";
                                                                                                                                }
                                                                                                                                int i = R.string.language_null;
                                                                                                                                if (!k.a(str, contextA.getString(i))) {
                                                                                                                                    return str;
                                                                                                                                }
                                                                                                                                String string15 = contextA.getString(i);
                                                                                                                                k.e(string15, "mContext.getString(R.string.language_null)");
                                                                                                                                return string15;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    return "Malay (macrolanguage)";
                                                                }
                                                                return "Maori";
                                                            }
                                                            return "Macedonian";
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        return str5;
                                    }
                                }
                            }
                            return "Welsh";
                        }
                        return str4;
                    }
                    return str3;
                }
                return "Tibetan";
            }
            return str2;
        }
        return "Albanian";
    }

    public final void putAduioRecord(String str, DefinitionBean definitionBean) {
        k.f(str, "key");
        k.f(definitionBean, "definitionBean");
        SourceBean selectSource = definitionBean.getSelectSource();
        if (selectSource.getSelectAudio() < 0 || selectSource.getSelectAudio() >= selectSource.getAudioInfoList().size()) {
            return;
        }
        putAduioRecord(str, definitionBean.getSelectSourceIndex(), selectSource.getAudioInfoList().get(selectSource.getSelectAudio()).getLanguage(), selectSource.getSelectAudio());
    }

    public final void clearRealAudioMap() {
        recordRealAudioMap.clear();
    }

    public final void clearSelectAudio() {
        recordAudioMap.clear();
    }

    public final void clearSelectSubTitle() {
        recordSubTitleMap.clear();
    }

    public final void clearSelectSwitch() {
        recordSubtitleSwitch.clear();
    }

    public final void clearSubtitleColor() {
        recordSubtitleColorMap.clear();
    }

    public final void clearSubtitleSize() {
        recordSubtitleSizeMap.clear();
    }

    public final RecordAudioInfoBean getAduioRecord(String str) {
        k.f(str, "key");
        return recordAudioMap.get(str);
    }

    public final int getGlobalSettingSubtitle() {
        String str = (String) l1.b.d().f("key_setting_subtitle", a.a.a().m());
        if (l.t(str, "pt", false, 2, null)) {
            return 0;
        }
        if (l.t(str, "es", false, 2, null)) {
            return 1;
        }
        return l.t(str, "en", false, 2, null) ? 2 : -1;
    }

    public final String getRealAudioMap(String str) {
        k.f(str, "key");
        return recordRealAudioMap.get(str);
    }

    public final HashMap<String, String> getRecordRealAudioMap() {
        return recordRealAudioMap;
    }

    public final boolean getSUBTITLE_SWITCH() {
        return SUBTITLE_SWITCH;
    }

    public final RecordSubtitleInfoBean getSelectSubtitle(String str) {
        k.f(str, "key");
        return recordSubTitleMap.get(str);
    }

    public final Boolean getSelectSwitch(String str) {
        k.f(str, "key");
        return recordSubtitleSwitch.get(str);
    }

    public final Integer getSubtitleColor(String str) {
        k.f(str, "key");
        return recordSubtitleColorMap.get(str);
    }

    public final Integer getSubtitleSize(String str) {
        k.f(str, "key");
        return recordSubtitleSizeMap.get(str);
    }

    public final void putRealAudioMap(String str, String str2) {
        k.f(str, "key");
        k.f(str2, "realAudio");
        recordRealAudioMap.put(str, str2);
    }

    public final void putSelectSubtitle(String str, int i, String str2) {
        k.f(str, "key");
        k.f(str2, "subTitleLanguage");
        if (TextUtils.isEmpty(str) || i < 0) {
            return;
        }
        HashMap<String, RecordSubtitleInfoBean> map = recordSubTitleMap;
        RecordSubtitleInfoBean recordSubtitleInfoBean = map.get(str);
        if (recordSubtitleInfoBean == null) {
            map.put(str, new RecordSubtitleInfoBean(i, str2));
        } else {
            recordSubtitleInfoBean.setSubtitleIndex(i);
            recordSubtitleInfoBean.setSubTitleLanguage(str2);
        }
    }

    public final void putSubtitleColor(String str, int i) {
        k.f(str, "key");
        recordSubtitleColorMap.put(str, Integer.valueOf(i));
    }

    public final void putSubtitleSize(String str, int i) {
        k.f(str, "key");
        recordSubtitleSizeMap.put(str, Integer.valueOf(i));
    }

    public final void putSubtitleSwitch(String str, boolean z) {
        k.f(str, "key");
        recordSubtitleSwitch.put(str, Boolean.valueOf(z));
    }

    public final void setSUBTITLE_SWITCH(boolean z) {
        SUBTITLE_SWITCH = z;
    }

    private final void putAduioRecord(String str, int i, String str2, int i2) {
        if (TextUtils.isEmpty(str) || i < 0 || i2 < 0) {
            return;
        }
        HashMap<String, RecordAudioInfoBean> map = recordAudioMap;
        RecordAudioInfoBean recordAudioInfoBean = map.get(str);
        if (recordAudioInfoBean == null) {
            map.put(str, new RecordAudioInfoBean(i, str2, i2));
            return;
        }
        recordAudioInfoBean.setSourceIndex(i);
        recordAudioInfoBean.setAudio(str2);
        recordAudioInfoBean.setAudioIndex(i2);
    }
}
