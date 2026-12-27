package com.luutinhit.launcherios;

import a1.C0156f;
import a1.C0157g;
import android.content.Context;
import androidx.media.j;
import com.bumptech.glide.module.AppGlideModule;
import com.google.android.gms.ads.internal.util.x;

/* loaded from: classes.dex */
public class GlideAppModule extends AppGlideModule {
    /* JADX WARN: Type inference failed for: r4v2, types: [com.google.android.gms.ads.internal.util.x, b1.e] */
    @Override // com.bumptech.glide.module.AppGlideModule
    public final void applyOptions(Context context, com.bumptech.glide.f fVar) {
        if (LauncherIOSApplication.b(context)) {
            fVar.f6771f = new x(2, 4194304L);
            fVar.f6770d = new C0157g(4194304L);
            fVar.e = new C0156f(1048576);
            fVar.f6777m = new j(2, (o1.e) new o1.a().o(X0.a.f4034l));
        }
    }
}
