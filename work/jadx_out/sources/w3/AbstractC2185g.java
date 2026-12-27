package w3;

import android.app.AppOpsManager;
import android.app.usage.UsageStats;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: w3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2185g {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f24769a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f24770b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static volatile boolean f24771c = false;

    public static double a(long j6, double d6, long j7, long j8, long j9) {
        if (j6 <= 0 && j7 <= 0) {
            return -1.0d;
        }
        return Math.min(12.0d, (Math.max(0L, j8) / 600000.0d) * 1.5d) + Math.min(40.0d, Math.max(0.0d, d6) * 2.5d) + (12.0d / ((Math.max(0.0d, (j9 - Math.max(j6, j7)) / 3600000.0d) / 4.0d) + 1.0d));
    }

    public static void b(Context context) {
        if (!f24771c) {
            synchronized (f24769a) {
                if (f24771c) {
                    return;
                }
                try {
                    String string = context.getSharedPreferences("app_recency_stats", 0).getString("entries_v1", null);
                    if (!TextUtils.isEmpty(string)) {
                        JSONArray jSONArray = new JSONArray(string);
                        int min = Math.min(jSONArray.length(), 64);
                        for (int i6 = 0; i6 < min; i6++) {
                            JSONObject optJSONObject = jSONArray.optJSONObject(i6);
                            if (optJSONObject != null) {
                                String optString = optJSONObject.optString("c", "");
                                long optLong = optJSONObject.optLong("t", 0L);
                                double optDouble = optJSONObject.optDouble("s", 0.0d);
                                if (!TextUtils.isEmpty(optString) && optLong > 0 && optDouble > 0.0d && !Double.isInfinite(optDouble)) {
                                    f24770b.put(optString, new C2183e(optLong, optDouble));
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    try {
                        th.getMessage();
                    } finally {
                        f24771c = true;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.Map] */
    public static C2184f c(Context context) {
        HashMap hashMap;
        Map map;
        Context applicationContext = context.getApplicationContext();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (f24769a) {
            try {
                b(applicationContext);
                ConcurrentHashMap concurrentHashMap = f24770b;
                if (concurrentHashMap.isEmpty()) {
                    hashMap = Collections.EMPTY_MAP;
                } else {
                    hashMap = new HashMap(concurrentHashMap);
                }
            } finally {
            }
        }
        if (Build.VERSION.SDK_INT < 22) {
            map = Collections.EMPTY_MAP;
        } else {
            try {
                AppOpsManager appOpsManager = (AppOpsManager) applicationContext.getSystemService("appops");
                if (appOpsManager == null) {
                    map = Collections.EMPTY_MAP;
                } else if (appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), applicationContext.getPackageName()) != 0) {
                    map = Collections.EMPTY_MAP;
                } else {
                    UsageStatsManager usageStatsManager = (UsageStatsManager) applicationContext.getSystemService("usagestats");
                    if (usageStatsManager == null) {
                        map = Collections.EMPTY_MAP;
                    } else {
                        List<UsageStats> queryUsageStats = usageStatsManager.queryUsageStats(0, Math.max(0L, currentTimeMillis - 604800000), currentTimeMillis);
                        if (queryUsageStats != null && !queryUsageStats.isEmpty()) {
                            HashMap hashMap2 = new HashMap();
                            for (UsageStats usageStats : queryUsageStats) {
                                if (usageStats != null) {
                                    String packageName = usageStats.getPackageName();
                                    if (!TextUtils.isEmpty(packageName)) {
                                        long lastTimeUsed = usageStats.getLastTimeUsed();
                                        long totalTimeInForeground = usageStats.getTotalTimeInForeground();
                                        if (lastTimeUsed > 0 || totalTimeInForeground > 0) {
                                            C2182d c2182d = (C2182d) hashMap2.get(packageName);
                                            if (c2182d == null) {
                                                hashMap2.put(packageName, new C2182d(lastTimeUsed, totalTimeInForeground));
                                            } else {
                                                hashMap2.put(packageName, new C2182d(Math.max(c2182d.f24750a, lastTimeUsed), c2182d.f24751b + totalTimeInForeground));
                                            }
                                        }
                                    }
                                }
                            }
                            map = hashMap2;
                        }
                        map = Collections.EMPTY_MAP;
                    }
                }
            } catch (Throwable unused) {
                map = Collections.EMPTY_MAP;
            }
        }
        return new C2184f(hashMap, map, currentTimeMillis);
    }

    public static void d(Context context) {
        try {
            JSONArray jSONArray = new JSONArray();
            int i6 = 0;
            for (Map.Entry entry : f24770b.entrySet()) {
                if (i6 >= 64) {
                    break;
                }
                C2183e c2183e = (C2183e) entry.getValue();
                if (c2183e != null) {
                    long j6 = c2183e.f24754a;
                    if (j6 > 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("c", entry.getKey());
                        jSONObject.put("t", j6);
                        jSONObject.put("s", Math.round(c2183e.f24755b * 100.0d) / 100.0d);
                        jSONArray.put(jSONObject);
                        i6++;
                    }
                }
            }
            context.getSharedPreferences("app_recency_stats", 0).edit().putString("entries_v1", jSONArray.toString()).apply();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void e(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            Context applicationContext = context.getApplicationContext();
            final long currentTimeMillis = System.currentTimeMillis();
            try {
                synchronized (f24769a) {
                    try {
                        b(applicationContext);
                        ConcurrentHashMap concurrentHashMap = f24770b;
                        C2183e c2183e = (C2183e) concurrentHashMap.get(str);
                        double d6 = 1.0d;
                        if (c2183e != null) {
                            if (c2183e.f24754a > 0) {
                                d6 = 1.0d + (c2183e.f24755b * Math.pow(0.5d, Math.max(0.0d, (currentTimeMillis - r7) / 8.64E7d) / 7.0d));
                            }
                        }
                        concurrentHashMap.put(str, new C2183e(currentTimeMillis, d6));
                        if (concurrentHashMap.size() > 64) {
                            ArrayList arrayList = new ArrayList(concurrentHashMap.entrySet());
                            Collections.sort(arrayList, new Comparator() { // from class: w3.c
                                @Override // java.util.Comparator
                                public final int compare(Object obj, Object obj2) {
                                    C2183e c2183e2 = (C2183e) ((Map.Entry) obj).getValue();
                                    C2183e c2183e3 = (C2183e) ((Map.Entry) obj2).getValue();
                                    long j6 = c2183e2.f24754a;
                                    double d7 = c2183e2.f24755b;
                                    long j7 = currentTimeMillis;
                                    int compare = Double.compare(AbstractC2185g.a(c2183e3.f24754a, c2183e3.f24755b, 0L, 0L, j7), AbstractC2185g.a(j6, d7, 0L, 0L, j7));
                                    if (compare != 0) {
                                        return compare;
                                    }
                                    return Long.compare(c2183e3.f24754a, c2183e2.f24754a);
                                }
                            });
                            for (int i6 = 64; i6 < arrayList.size(); i6++) {
                                concurrentHashMap.remove(((Map.Entry) arrayList.get(i6)).getKey());
                            }
                        }
                        d(applicationContext);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    public static void f(int i6) {
        if (i6 != 15 && i6 < 60) {
            return;
        }
        synchronized (f24769a) {
            f24770b.clear();
            f24771c = false;
        }
    }
}
