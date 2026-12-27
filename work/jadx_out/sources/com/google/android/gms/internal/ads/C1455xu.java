package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.xu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1455xu {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f15462f = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f15463a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f15464b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15465c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15466d;
    public final int e;

    static {
        G7.a("media3.datasource");
    }

    public C1455xu(Uri uri, long j6, long j7) {
        this(uri, Collections.EMPTY_MAP, j6, j7, 0);
    }

    public final String toString() {
        StringBuilder p5 = AbstractC1854a.p("DataSpec[GET ", this.f15463a.toString(), ", ");
        p5.append(this.f15465c);
        p5.append(", ");
        p5.append(this.f15466d);
        p5.append(", null, ");
        return Up.p(p5, this.e, "]");
    }

    public C1455xu(Uri uri, Map map, long j6, long j7, int i6) {
        boolean z5 = false;
        boolean z6 = j6 >= 0;
        K.M(z6);
        K.M(z6);
        if (j7 <= 0) {
            j7 = j7 == -1 ? -1L : j7;
            K.M(z5);
            uri.getClass();
            this.f15463a = uri;
            this.f15464b = Collections.unmodifiableMap(new HashMap(map));
            this.f15465c = j6;
            this.f15466d = j7;
            this.e = i6;
        }
        z5 = true;
        K.M(z5);
        uri.getClass();
        this.f15463a = uri;
        this.f15464b = Collections.unmodifiableMap(new HashMap(map));
        this.f15465c = j6;
        this.f15466d = j7;
        this.e = i6;
    }
}
