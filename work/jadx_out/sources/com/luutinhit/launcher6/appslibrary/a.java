package com.luutinhit.launcher6.appslibrary;

import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import com.luutinhit.launcher6.C1558c;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f17649a = {"game", "gaming", "arcade", "puzzle", "casino", "chess", "sudoku", "solitaire", "rovio", "supercell", "king.", "gameloft", "ea.game", "ubisoft", "zynga", "miniclip", "mojang", "activision", "tencent.ig", "dts.freefire", "garena", "vng.mlbbvn", "mobile.legends", "mihoyo", "cognosphere", "genshin", "honkai", "roblox", "brawlstars", "clashofclans", "clashroyale", "candycrush", "subwaysurf", "kiloo", "outfit7", "halfbrick", "ketchapp", "voodoo", "playrix", "netmarble", "nexon", "com2us", "bandainamco", "squareenix", "konami", "capcom", "sega", "nintendo", "nianticlabs", "pokemongo", "pubg", "fortnite", "epicgames", "riotgames", "wildrift"};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f17650b = {"facebook", "instagram", "whatsapp", "telegram", "messenger", "snapchat", "twitter", "zhiliaoapp.musically", "ss.android.ugc.trill", "tiktok", "zing.zalo", "zalo", "viber", "line.android", "naver.line", "kakao.talk", "kakaotalk", "wechat", "tencent.mm", "discord", "reddit", "pinterest", "linkedin", "threads", "tumblr", "skype", "tinder", "bumble", "badoo", "grindr", "weibo", "qq", "signal", "threema", "mastodon", "bluesky", "vkontakte", "ok.ru", "meetup", "quora", "chat", "social", "dating", "community", "forum", "message", "messaging", "sms", "mms", "dialer", "contacts", "phone", "call", "telecom", "incallui"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f17651c = {"music", "audio", "podcast", "radio", "spotify", "soundcloud", "deezer", "tidal", "pandora", "shazam", "zing.mp3", "nhaccuatui", "apple.android.music", "youtubemusic", "apps.youtube.music", "poweramp", "maxmpz", "aimp", "blackplayer", "musicolet", "audiomack", "audible", "audiobook", "equalizer", "ringtone", "soundrecorder", "voicerecorder", "recorder", "karaoke", "starmaker", "smule", "tunein", "fmradio", "mp3", "guitar", "piano", "metronome", "beat", "dj"};

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f17652d = {"video", "movie", "cinema", "film", "tv", "stream", "player", "youtube", "netflix", "disney", "hbo", "primevideo", "amazon.avod", "hulu", "twitch", "vimeo", "dailymotion", "iqiyi", "wetv", "viu", "fptplay", "tv360", "vieon", "vtvgo", "galaxyplay", "bilibili", "crunchyroll", "plex", "kodi", "mxtech.videoplayer", "mxplayer", "videolan.vlc", "vlc", "kmplayer", "bsplayer", "cast", "iptv", "tiktok.tv", "capcut", "lemon.lvoverseas", "kinemaster", "powerdirector", "inshot", "vivavideo", "screenrecorder"};
    public static final String[] e = {"photo", "image", "gallery", "camera", "picture", "wallpaper", "album", "selfie", "pixlr", "lightroom", "photoshop", "snapseed", "vsco", "picsart", "canva", "meitu", "b612", "snowcorp", "ulike", "foodie", "beautyplus", "faceapp", "remini", "photoroom", "collage", "scanner", "camscanner", "lens", "gcam", "opencamera", "retouch", "sketch", "draw", "paint", "illustrator", "art"};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f17653f = {"news", "newspaper", "magazine", "reader", "rss", "feedly", "flipboard", "pocket", "medium", "substack", "bbc", "cnn", "nytimes", "reuters", "guardian", "bloomberg", "wsj", "washingtonpost", "vnexpress", "baomoi", "tuoitre", "thanhnien", "dantri", "vietnamnet", "kenh14", "cafef", "znews", "zingnews", "soha", "24h", "daily", "times", "post", "herald", "tribune", "journal", "press", "weather", "forecast", "accuweather", "windy", "wattpad", "manga", "comic", "webtoon", "kindle", "ebook", "book"};
    public static final String[] g = {"map", "maps", "navigation", "gps", "transit", "transport", "travel", "flight", "hotel", "booking", "airbnb", "agoda", "traveloka", "expedia", "tripadvisor", "klook", "skyscanner", "kayak", "uber", "grab", "gojek", "be.group", "xanhsm", "gsm", "lyft", "bolt", "indriver", "waze", "here.app", "sygic", "osmand", "compass", "bus", "metro", "train", "airline", "vietjet", "vietnamairlines", "bambooairways", "parking", "radar", "earth", "streetview", "location", "tour"};

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f17654h = {"shop", "shopping", "store", "market", "mall", "buy", "deal", "coupon", "voucher", "ecommerce", "amazon", "ebay", "aliexpress", "alibaba", "taobao", "tmall", "jd.com", "shopee", "lazada", "tiki", "sendo", "tiktokshop", "shein", "temu", "walmart", "target", "bestbuy", "costco", "ikea", "uniqlo", "zara", "nike", "adidas", "food", "delivery", "shopeefood", "grabfood", "baemin", "gofood", "doordash", "ubereats", "instacart", "bank", "banking", "finance", "financial", "wallet", "pay", "payment", "money", "credit", "loan", "invest", "stock", "crypto", "bitcoin", "binance", "coinbase", "metamask", "trustwallet", "paypal", "venmo", "cashapp", "revolut", "wise", "stripe", "momo", "zalopay", "vnpay", "viettelpay", "viettelmoney", "shopeepay", "vietcombank", "techcombank", "mbbank", "mbmobile", "tpbank", "vpbank", "acb", "bidv", "vietinbank", "ipay", "agribank", "sacombank", "hdbank", "vib", "ocb", "msb", "seabank", "lpbank", "shinhan", "timo", "cake", "tnex", "dnse", "ssi", "vndirect", "tcbs", "mirae", "vps", "finhay", "infina", "tax", "etus", "insurance", "bhxh", "vssid"};

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f17655i = {"health", "fitness", "workout", "gym", "exercise", "sport", "run", "running", "walk", "step", "pedometer", "cycling", "bike", "swim", "yoga", "meditation", "mindfulness", "sleep", "calm", "headspace", "strava", "nike.plusgps", "adidas.app", "garmin", "fitbit", "zepp", "xiaomi.hm.health", "mifit", "huawei.health", "sec.android.app.shealth", "shealth", "google.android.apps.fitness", "myfitnesspal", "loseit", "calorie", "diet", "nutrition", "water", "fasting", "period", "flo", "clue", "pregnancy", "medical", "medicine", "doctor", "hospital", "clinic", "pharmacy", "longchau", "pharmacity", "anankhang", "bookingcare", "medpro", "youmed", "heart", "pulse", "blood"};

    /* renamed from: j, reason: collision with root package name */
    public static final String[] f17656j = {"edu", "education", "learn", "learning", "study", "school", "college", "university", "academy", "course", "class", "classroom", "lesson", "tutor", "teacher", "student", "exam", "quiz", "test", "flashcard", "dictionary", "translate", "translator", "language", "english", "duolingo", "memrise", "busuu", "babbel", "elsa", "cake.english", "coursera", "udemy", "edx", "khanacademy", "skillshare", "linkedin.learning", "brilliant", "sololearn", "mimo", "photomath", "math", "qanda", "hocmai", "vietjack", "loigiaihay", "olm", "azota", "vioedu", "vnedu", "smas", "enetviet", "quizlet", "anki", "wikipedia", "bible", "quran", "buddha", "religion"};

    /* renamed from: k, reason: collision with root package name */
    public static final String[] f17657k = {"office", "word", "excel", "powerpoint", "docs", "sheets", "slides", "pdf", "acrobat", "wps", "polarisoffic", "hancom", "note", "notes", "notebook", "notepad", "evernote", "onenote", "notion", "obsidian", "keep", "todo", "task", "ticktick", "todoist", "anydo", "trello", "asana", "jira", "slack", "teams", "zoom", "meet", "webex", "calendar", "schedule", "reminder", "alarm", "clock", "timer", "stopwatch", "mail", "email", "gmail", "outlook", "yahoo.mobile.client.android.mail", "spark", "protonmail", "thunderbird", "drive", "dropbox", "onedrive", "box.android", "mega", "cloud", "storage", "backup", "file", "files", "filemanager", "explorer", "archive", "zip", "rar", "7zip", "calculator", "calc", "converter", "keyboard", "inputmethod", "gboard", "swiftkey", "labankey", "browser", "chrome", "firefox", "opera", "brave", "edge", "vivaldi", "duckduckgo", "ucbrowser", "coccoc", "search", "assistant", "chatgpt", "openai", "claude", "gemini", "bard", "copilot", "perplexity", "deepseek", "password", "authenticator", "bitwarden", "1password", "lastpass", "dashlane", "vpn", "1111", "wireguard", "openvpn", "nordvpn", "expressvpn", "surfshark", "adguard", "security", "antivirus", "cleaner", "clean", "boost", "battery", "settings", "setting", "config", "control", "manager", "tool", "utility", "utilities", "remote", "printer", "print", "share", "transfer", "wifi", "bluetooth", "qr", "barcode", "sim", "myviettel", "myvnpt", "mymobifone", "vneid", "dichvucong"};

    public static int a(C1558c c1558c) {
        String str;
        String str2;
        ComponentName componentName = c1558c.f17842E;
        String str3 = "";
        if (componentName != null && componentName.getPackageName() != null) {
            str = c1558c.f17842E.getPackageName().toLowerCase(Locale.ROOT);
        } else {
            ApplicationInfo applicationInfo = c1558c.f17843F;
            if (applicationInfo == null || (str2 = applicationInfo.packageName) == null) {
                str = "";
            } else {
                str = str2.toLowerCase(Locale.ROOT);
            }
        }
        CharSequence charSequence = c1558c.f18371y;
        if (charSequence != null) {
            str3 = charSequence.toString().toLowerCase(Locale.ROOT);
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        String[] strArr = f17657k;
        String[] strArr2 = f17653f;
        String[] strArr3 = f17656j;
        String[] strArr4 = f17655i;
        String[] strArr5 = g;
        String[] strArr6 = e;
        String[] strArr7 = f17652d;
        String[] strArr8 = f17651c;
        String[] strArr9 = f17650b;
        String[] strArr10 = f17654h;
        String[] strArr11 = f17649a;
        if (!isEmpty) {
            if (!b(str, strArr11)) {
                if (!b(str, strArr10)) {
                    if (!b(str, strArr9)) {
                        if (!b(str, strArr8)) {
                            if (!b(str, strArr7)) {
                                if (!b(str, strArr6)) {
                                    if (!b(str, strArr5)) {
                                        if (!b(str, strArr4)) {
                                            if (!b(str, strArr3)) {
                                                if (!b(str, strArr2)) {
                                                    if (b(str, strArr)) {
                                                        return 8;
                                                    }
                                                } else {
                                                    return 6;
                                                }
                                            } else {
                                                return 12;
                                            }
                                        } else {
                                            return 11;
                                        }
                                    } else {
                                        return 7;
                                    }
                                } else {
                                    return 4;
                                }
                            } else {
                                return 3;
                            }
                        } else {
                            return 2;
                        }
                    } else {
                        return 5;
                    }
                } else {
                    return 10;
                }
            } else {
                return 1;
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            if (b(str3, strArr11)) {
                return 1;
            }
            if (b(str3, strArr10)) {
                return 10;
            }
            if (b(str3, strArr9)) {
                return 5;
            }
            if (b(str3, strArr8)) {
                return 2;
            }
            if (b(str3, strArr7)) {
                return 3;
            }
            if (b(str3, strArr6)) {
                return 4;
            }
            if (b(str3, strArr5)) {
                return 7;
            }
            if (b(str3, strArr4)) {
                return 11;
            }
            if (b(str3, strArr3)) {
                return 12;
            }
            if (b(str3, strArr2)) {
                return 6;
            }
            if (b(str3, strArr)) {
                return 8;
            }
            return 0;
        }
        return 0;
    }

    public static boolean b(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }
}
