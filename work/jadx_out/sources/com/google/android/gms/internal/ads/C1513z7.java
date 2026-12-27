package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.z7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1513z7 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f15744a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f15745b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f15746c;

    public C1513z7(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f15745b = linkedHashMap;
        this.f15746c = new Object();
        linkedHashMap.put("action", "make_wv");
        linkedHashMap.put("ad_format", str);
    }

    public static final C1425x7 d() {
        A1.r.f67A.f75j.getClass();
        return new C1425x7(SystemClock.elapsedRealtime(), null, null);
    }

    public final C1469y7 a() {
        C1469y7 c1469y7;
        boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue();
        StringBuilder sb = new StringBuilder();
        HashMap hashMap = new HashMap();
        synchronized (this.f15746c) {
            try {
                for (C1425x7 c1425x7 : this.f15744a) {
                    long j6 = c1425x7.f15272a;
                    String str = c1425x7.f15273b;
                    C1425x7 c1425x72 = c1425x7.f15274c;
                    if (c1425x72 != null && j6 > 0) {
                        long j7 = j6 - c1425x72.f15272a;
                        sb.append(str);
                        sb.append('.');
                        sb.append(j7);
                        sb.append(',');
                        if (booleanValue) {
                            if (!hashMap.containsKey(Long.valueOf(c1425x72.f15272a))) {
                                hashMap.put(Long.valueOf(c1425x72.f15272a), new StringBuilder(str));
                            } else {
                                StringBuilder sb2 = (StringBuilder) hashMap.get(Long.valueOf(c1425x72.f15272a));
                                sb2.append('+');
                                sb2.append(str);
                            }
                        }
                    }
                }
                this.f15744a.clear();
                String str2 = null;
                if (!TextUtils.isEmpty(null)) {
                    sb.append((String) null);
                } else if (sb.length() > 0) {
                    sb.setLength(sb.length() - 1);
                }
                StringBuilder sb3 = new StringBuilder();
                if (booleanValue) {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        sb3.append((CharSequence) entry.getValue());
                        sb3.append('.');
                        long longValue = ((Long) entry.getKey()).longValue();
                        A1.r rVar = A1.r.f67A;
                        rVar.f75j.getClass();
                        long currentTimeMillis = System.currentTimeMillis();
                        rVar.f75j.getClass();
                        sb3.append(currentTimeMillis + (longValue - SystemClock.elapsedRealtime()));
                        sb3.append(',');
                    }
                    if (sb3.length() > 0) {
                        sb3.setLength(sb3.length() - 1);
                    }
                    str2 = sb3.toString();
                }
                c1469y7 = new C1469y7(sb.toString(), str2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1469y7;
    }

    public final void b(String str, String str2) {
        Q0.j c6;
        if (!TextUtils.isEmpty(str2) && (c6 = A1.r.f67A.g.c()) != null) {
            synchronized (this.f15746c) {
                C1381w7 c1381w7 = (C1381w7) ((HashMap) c6.f2694c).get(str);
                if (c1381w7 == null) {
                    c1381w7 = C1381w7.f15112b;
                }
                LinkedHashMap linkedHashMap = this.f15745b;
                linkedHashMap.put(str, c1381w7.a((String) linkedHashMap.get(str), str2));
            }
        }
    }

    public final void c(C1425x7 c1425x7, long j6, String... strArr) {
        synchronized (this.f15746c) {
            this.f15744a.add(new C1425x7(j6, strArr[0], c1425x7));
        }
    }
}
