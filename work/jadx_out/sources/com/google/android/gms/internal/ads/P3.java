package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class P3 {

    /* renamed from: a, reason: collision with root package name */
    public long f9688a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9689b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9690c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9691d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9692f;
    public final long g;

    /* renamed from: h, reason: collision with root package name */
    public final List f9693h;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public P3(String str, C1421x3 c1421x3) {
        this(str, r2, r3, r5, r7, r9, r0);
        String str2 = c1421x3.f15267b;
        long j6 = c1421x3.f15268c;
        long j7 = c1421x3.f15269d;
        long j8 = c1421x3.e;
        long j9 = c1421x3.f15270f;
        List list = c1421x3.f15271h;
        if (list == 0) {
            Map map = c1421x3.g;
            list = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                list.add(new B3((String) entry.getKey(), (String) entry.getValue()));
            }
        }
    }

    public static P3 a(Q3 q32) {
        List arrayList;
        if (P3.h.d(q32) == 538247942) {
            String g = P3.h.g(q32);
            String g5 = P3.h.g(q32);
            long e = P3.h.e(q32);
            long e4 = P3.h.e(q32);
            long e6 = P3.h.e(q32);
            long e7 = P3.h.e(q32);
            int d6 = P3.h.d(q32);
            if (d6 >= 0) {
                if (d6 == 0) {
                    arrayList = Collections.EMPTY_LIST;
                } else {
                    arrayList = new ArrayList();
                }
                List list = arrayList;
                for (int i6 = 0; i6 < d6; i6++) {
                    list.add(new B3(P3.h.g(q32).intern(), P3.h.g(q32).intern()));
                }
                return new P3(g, g5, e, e4, e6, e7, list);
            }
            throw new IOException(Up.j(d6, "readHeaderList size="));
        }
        throw new IOException();
    }

    public P3(String str, String str2, long j6, long j7, long j8, long j9, List list) {
        this.f9689b = str;
        this.f9690c = true == "".equals(str2) ? null : str2;
        this.f9691d = j6;
        this.e = j7;
        this.f9692f = j8;
        this.g = j9;
        this.f9693h = list;
    }
}
