package P3;

import android.text.TextUtils;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcherios.themestudio.PopularThemesActivity;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f2520a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f2521b;

    /* renamed from: c, reason: collision with root package name */
    public static final CopyOnWriteArrayList f2522c;

    static {
        ArrayList arrayList = new ArrayList(36);
        f2520a = arrayList;
        f2521b = new HashSet(40);
        f2522c = new CopyOnWriteArrayList();
        arrayList.add(new l("christmas_wonderland", R.string.theme_preset_christmas_wonderland, "christmas", R.drawable.bg_theme_christmas_wonderland, 3, 66, 58, -8331542, -8591144, 18, 1, 12, 25, true, -13842264, -14925970));
        arrayList.add(new l("christmas_chalet", R.string.theme_preset_christmas_chalet, "christmas", R.drawable.bg_theme_christmas_chalet, 3, 70, 44, -13702, -11380, 15, 1, 12, 25, true, -673969, -15786442));
        arrayList.add(new l("sunset_liquid", R.string.theme_preset_sunset, "liquid", R.drawable.bg_theme_sunset_liquid, 3, 68, 42, -30107, -24963, 16, 2, 0, 0, false, -53896, -30208));
        arrayList.add(new l("ocean_deep", R.string.theme_preset_ocean, "liquid", R.drawable.bg_theme_ocean_deep, 3, 72, 55, -12409355, -14043402, 16, 6, 0, 0, true, -16726273, -16756012));
        arrayList.add(new l("pastel_aurora", R.string.theme_preset_aurora, "liquid", R.drawable.bg_theme_pastel_aurora, 3, 64, 30, -5005861, -3238952, 14, 2, 0, 0, false, -6189871, -277781));
        arrayList.add(new l("christmas_winter_light_trail", R.string.theme_preset_christmas_winter_light_trail, "christmas", R.drawable.bg_theme_christmas_winter_light_trail, 3, 68, 48, -13686, -9560, 15, 1, 12, 25, true, -2513300, -13945529));
        arrayList.add(new l("christmas_cocoa", R.string.theme_preset_christmas_cocoa, "christmas", 0, 3, 65, 42, -2643858, -1521506, 14, 1, 12, 25, true, -2845350, -13745844));
        arrayList.add(new l("christmas_market", R.string.theme_preset_christmas_market, "christmas", 0, 3, 68, 46, -12432, -9842, 16, 1, 12, 25, true, -871359, -11903622));
        arrayList.add(new l("christmas_pine_trail", R.string.theme_preset_christmas_pine_trail, "christmas", 0, 3, 64, 55, -6499073, -4661505, 16, 1, 12, 25, false, -8997400, -868253));
        arrayList.add(new l("christmas_hearth", R.string.theme_preset_christmas_hearth, "christmas", 0, 0, 72, 38, -22195, -18586, 0, 3, 12, 25, true, -2528473, -12770540));
        arrayList.add(new l("christmas_bauble", R.string.theme_preset_christmas_bauble, "christmas", 0, 3, 66, 50, -30080, -2298891, 14, 3, 12, 25, false, -4711132, -13347002));
        arrayList.add(new l("christmas_sleigh", R.string.theme_preset_christmas_sleigh, "christmas", 0, 3, 64, 50, -13960, -10072, 14, 1, 12, 25, false, -3786182, -1660842));
        arrayList.add(new l("christmas_ornaments", R.string.theme_preset_christmas_ornaments, "christmas", 0, 2, 70, 45, -1523344, -668038, 18, 3, 12, 25, true, -4907223, -13739714));
        arrayList.add(new l("christmas_gifts", R.string.theme_preset_christmas_gifts, "christmas", 0, 1, 66, 48, -4769216, -1526600, 0, 3, 12, 25, false, -6411726, -14263230));
        arrayList.add(new l("christmas_presents", R.string.theme_preset_christmas_presents, "christmas", 0, 0, 70, 40, -1656726, -11904, 0, 3, 12, 25, true, -6085074, -12886470));
        arrayList.add(new l("christmas_spices", R.string.theme_preset_christmas_spices, "christmas", 0, 2, 68, 42, -1663661, -870791, 18, 3, 12, 25, true, -3708120, -12887751));
        arrayList.add(new l("christmas_street", R.string.theme_preset_christmas_street, "christmas", 0, 0, 68, 45, -866688, -1521514, 0, 1, 12, 25, true, -4699591, -12563879));
        arrayList.add(new l("christmas_village", R.string.theme_preset_christmas_village, "christmas", 0, 3, 68, 48, -10880, -12410, 16, 1, 12, 25, true, -18611, -14730394));
        arrayList.add(new l("christmas_magic", R.string.theme_preset_christmas_magic, "christmas", 0, 1, 68, 45, -7288071, -4660481, 0, 1, 12, 25, false, -8468225, -2541527));
        arrayList.add(new l("christmas_cozy", R.string.theme_preset_christmas_cozy, "christmas", 0, 0, 72, 38, -18611, -21158, 0, 3, 12, 25, true, -7594716, -15055055));
        arrayList.add(new l("christmas_cabin", R.string.theme_preset_christmas_cabin, "christmas", 0, 3, 70, 42, -13184, -16778, 16, 1, 12, 25, true, -26624, -15062966));
        arrayList.add(new l("tet_reunion", R.string.theme_preset_tet_reunion, "lunar_new_year", 0, 2, 70, 45, -30080, -44462, 20, 4, 2, 1, false, -2937041, -19712));
        arrayList.add(new l("tet_prosperity", R.string.theme_preset_tet_prosperity, "lunar_new_year", 0, 2, 70, 50, -10929, -16121, 20, 4, 2, 1, false, -4776932, -10929));
        arrayList.add(new l("spring_sakura", R.string.theme_preset_sakura_spring, "seasons", 0, 3, 64, 35, -18744, -18224, 16, 2, 3, 25, false, -24907, -8268550));
        arrayList.add(new l("summer_coast", R.string.theme_preset_summer_coast, "seasons", 0, 1, 62, 45, -11677471, -12525360, 0, 6, 6, 21, false, -14235942, -16611119));
        arrayList.add(new l("autumn_maple", R.string.theme_preset_autumn_maple, "seasons", 0, 3, 70, 40, -30107, -36797, 18, 5, 10, 15, true, -1683200, -4776932));
        arrayList.add(new l("valentine_rose", R.string.theme_preset_valentine_rose, "seasons", 0, 3, 68, 52, -749647, -32597, 18, 2, 2, 14, true, -1499549, -11923922));
        arrayList.add(new l("alpine_lake", R.string.theme_preset_alpine_lake, "nature", 0, 3, 66, 45, -8268550, -8331542, 14, 6, 0, 0, false, -14235942, -14983648));
        arrayList.add(new l("misty_peaks", R.string.theme_preset_misty_peaks, "nature", 0, 3, 68, 40, -13184, -18611, 16, 2, 0, 0, false, -22746, -13154481));
        arrayList.add(new l("milky_way", R.string.theme_preset_milky_way, "nature", 0, 0, 74, 58, -6313766, -8812853, 0, 7, 0, 0, true, -12627531, -15920873));
        arrayList.add(new l("emerald_leaf", R.string.theme_preset_emerald, "nature", 0, 0, 70, 45, -10044566, -11751600, 0, 6, 0, 0, true, -13730510, -16046830));
        arrayList.add(new l("lotus_blossom", R.string.theme_preset_lotus, "nature", 0, 3, 66, 45, -749647, -476208, 14, 6, 0, 0, false, -1023342, -14983648));
        arrayList.add(new l("solar_amber", R.string.theme_preset_amber, "dark", 0, 0, 70, 48, -18611, -26624, 0, 7, 0, 0, true, -22746, -11920384));
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = f2520a;
            if (i6 < arrayList2.size()) {
                f2521b.add(((l) arrayList2.get(i6)).a().toLowerCase(Locale.US));
                i6++;
            } else {
                return;
            }
        }
    }

    public static int a(l lVar, int i6, int i7) {
        int i8 = lVar.f2554u;
        if (i8 <= 0) {
            return 200;
        }
        int i9 = (((i8 - 1) * 30) + lVar.f2555v) - (((i6 - 1) * 30) + i7);
        if (i9 < -180) {
            i9 += 365;
        } else if (i9 > 180) {
            i9 -= 365;
        }
        if (i9 >= -5 && i9 <= 45) {
            return Math.max(0, i9 + 5);
        }
        if (i9 > 45 && i9 <= 110) {
            return i9 + 100;
        }
        if (i9 < 0) {
            i9 += 365;
        }
        return i9 + Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT;
    }

    public static ArrayList b(PopularThemesActivity popularThemesActivity, String str, String str2, String str3) {
        ArrayList d6;
        if ("new".equals(str)) {
            ArrayList arrayList = new ArrayList(f2522c);
            Collections.sort(arrayList, new D3.f(5));
            d6 = new ArrayList(arrayList.subList(0, Math.min(10, arrayList.size())));
        } else {
            d6 = d(str3);
            if (!"all".equals(str)) {
                ArrayList arrayList2 = new ArrayList();
                for (int i6 = 0; i6 < d6.size(); i6++) {
                    l lVar = (l) d6.get(i6);
                    if (str.equals(lVar.f2539d) || (("dark".equals(str) && lVar.f2556w) || ("seasons".equals(str) && "christmas".equals(lVar.f2539d)))) {
                        arrayList2.add(lVar);
                    }
                }
                d6 = arrayList2;
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            String lowerCase = str2.trim().toLowerCase(Locale.getDefault());
            if (!lowerCase.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (int i7 = 0; i7 < d6.size(); i7++) {
                    l lVar2 = (l) d6.get(i7);
                    String str4 = lVar2.f2538c;
                    if (TextUtils.isEmpty(str4)) {
                        int i8 = lVar2.f2537b;
                        if (i8 != 0) {
                            str4 = popularThemesActivity.getString(i8);
                        } else {
                            str4 = (String) i.c(lVar2.a()).f2524b;
                        }
                    }
                    if (str4.toLowerCase(Locale.getDefault()).contains(lowerCase) || lVar2.f2539d.toLowerCase(Locale.US).contains(lowerCase)) {
                        arrayList3.add(lVar2);
                    }
                }
                return arrayList3;
            }
        }
        return d6;
    }

    public static l c(String str) {
        if (!TextUtils.isEmpty(str)) {
            int i6 = 0;
            int i7 = 0;
            while (true) {
                CopyOnWriteArrayList copyOnWriteArrayList = f2522c;
                if (i7 >= copyOnWriteArrayList.size()) {
                    while (true) {
                        ArrayList arrayList = f2520a;
                        if (i6 < arrayList.size()) {
                            if (((l) arrayList.get(i6)).f2536a.equals(str)) {
                                return (l) arrayList.get(i6);
                            }
                            i6++;
                        } else {
                            return null;
                        }
                    }
                } else {
                    if (((l) copyOnWriteArrayList.get(i7)).f2536a.equals(str)) {
                        return (l) copyOnWriteArrayList.get(i7);
                    }
                    i7++;
                }
            }
        } else {
            return null;
        }
    }

    public static ArrayList d(final String str) {
        Calendar calendar = Calendar.getInstance();
        final int i6 = calendar.get(2) + 1;
        final int i7 = calendar.get(5);
        ArrayList arrayList = f2520a;
        int size = arrayList.size();
        CopyOnWriteArrayList copyOnWriteArrayList = f2522c;
        ArrayList arrayList2 = new ArrayList(copyOnWriteArrayList.size() + size);
        arrayList2.addAll(copyOnWriteArrayList);
        arrayList2.addAll(arrayList);
        Collections.sort(arrayList2, new Comparator() { // from class: P3.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int a6;
                int a7;
                boolean z5;
                l lVar = (l) obj;
                l lVar2 = (l) obj2;
                boolean b2 = lVar.b();
                int i8 = i6;
                int i9 = i7;
                if (b2) {
                    a6 = 1;
                } else {
                    a6 = g.a(lVar, i8, i9);
                }
                if (lVar2.b()) {
                    a7 = 1;
                } else {
                    a7 = g.a(lVar2, i8, i9);
                }
                if (a6 != a7) {
                    return Integer.compare(a6, a7);
                }
                if (lVar.b() && lVar2.b()) {
                    long j6 = lVar.f2559z;
                    long j7 = lVar2.f2559z;
                    if (j6 != j7) {
                        return Long.compare(j7, j6);
                    }
                }
                String str2 = str;
                boolean z6 = false;
                if (!TextUtils.isEmpty(str2) && str2.equals(lVar.f2536a)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!TextUtils.isEmpty(str2) && str2.equals(lVar2.f2536a)) {
                    z6 = true;
                }
                if (z5 != z6) {
                    if (z5) {
                        return -1;
                    }
                } else if (lVar.c() != lVar2.c()) {
                    if (lVar.c()) {
                        return -1;
                    }
                } else {
                    ArrayList arrayList3 = g.f2520a;
                    return Integer.compare(arrayList3.indexOf(lVar), arrayList3.indexOf(lVar2));
                }
                return 1;
            }
        });
        return arrayList2;
    }

    public static ArrayList e(String str) {
        ArrayList d6 = d(str);
        ArrayList arrayList = new ArrayList(10);
        for (int i6 = 0; i6 < d6.size(); i6++) {
            l lVar = (l) d6.get(i6);
            if (lVar.c() || (!TextUtils.isEmpty(str) && str.equals(lVar.f2536a))) {
                arrayList.add(lVar);
            }
        }
        for (int i7 = 0; i7 < d6.size() && arrayList.size() < 10; i7++) {
            l lVar2 = (l) d6.get(i7);
            if (!arrayList.contains(lVar2)) {
                arrayList.add(lVar2);
            }
        }
        return arrayList;
    }

    public static boolean f(ArrayList arrayList) {
        CopyOnWriteArrayList copyOnWriteArrayList = f2522c;
        if (copyOnWriteArrayList.size() == arrayList.size()) {
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                if (((l) copyOnWriteArrayList.get(i6)).f2536a.equals(((l) arrayList.get(i6)).f2536a)) {
                }
            }
            return false;
        }
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(arrayList);
        return true;
    }
}
