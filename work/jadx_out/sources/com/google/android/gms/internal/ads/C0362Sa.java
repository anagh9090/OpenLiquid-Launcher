package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.ads.Sa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0362Sa implements G1.n {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f10118a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10119b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10120c;

    /* renamed from: d, reason: collision with root package name */
    public final C1119q8 f10121d;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f10122f;
    public final ArrayList e = new ArrayList();
    public final HashMap g = new HashMap();

    public C0362Sa(HashSet hashSet, boolean z5, int i6, C1119q8 c1119q8, ArrayList arrayList, boolean z6) {
        this.f10118a = hashSet;
        this.f10119b = z5;
        this.f10120c = i6;
        this.f10121d = c1119q8;
        this.f10122f = z6;
        if (arrayList != null) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                String str = (String) obj;
                if (str.startsWith("custom:")) {
                    String[] split = str.split(":", 3);
                    if (split.length == 3) {
                        if ("true".equals(split[2])) {
                            this.g.put(split[1], Boolean.TRUE);
                        } else if ("false".equals(split[2])) {
                            this.g.put(split[1], Boolean.FALSE);
                        }
                    }
                } else {
                    this.e.add(str);
                }
            }
        }
    }

    @Override // G1.d
    public final boolean a() {
        return this.f10122f;
    }

    @Override // G1.d
    public final boolean b() {
        return this.f10119b;
    }

    @Override // G1.d
    public final Set c() {
        return this.f10118a;
    }

    @Override // G1.d
    public final int d() {
        return this.f10120c;
    }
}
