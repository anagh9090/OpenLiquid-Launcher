package com.google.android.gms.ads.internal.util;

import B1.B0;
import B1.C0035p;
import android.content.Context;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0922lo;
import com.google.android.gms.internal.ads.G3;
import com.google.android.gms.internal.ads.I3;
import com.google.android.gms.internal.ads.Us;
import java.io.File;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.ads.internal.util.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0243l extends C0922lo {

    /* renamed from: n, reason: collision with root package name */
    public final Context f7047n;

    public C0243l(Context context) {
        super(5);
        this.f7047n = context;
    }

    public static B0 j(Context context) {
        C0243l c0243l = new C0243l(context);
        File cacheDir = context.getCacheDir();
        int i6 = Us.f10477a;
        B0 b02 = new B0(new P3.h(new File(new File(cacheDir, "admob_volley").getPath())), c0243l);
        b02.d();
        return b02;
    }

    @Override // com.google.android.gms.internal.ads.C0922lo, com.google.android.gms.internal.ads.D3
    public final G3 f(I3 i32) {
        if (i32.f8692l == 0) {
            String str = (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14543X3);
            String str2 = i32.f8693m;
            if (Pattern.matches(str, str2)) {
                E1.f fVar = C0035p.f435f.f436a;
                T1.f fVar2 = T1.f.f3189b;
                Context context = this.f7047n;
                if (fVar2.c(context, 13400000) == 0) {
                    G3 f6 = new Z0.l(context).f(i32);
                    if (f6 != null) {
                        E.k("Got gmscore asset response: ".concat(String.valueOf(str2)));
                        return f6;
                    }
                    E.k("Failed to get gmscore asset response: ".concat(String.valueOf(str2)));
                }
            }
        }
        return super.f(i32);
    }
}
