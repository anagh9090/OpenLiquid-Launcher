package com.luutinhit.launcherios;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.l;
import com.bumptech.glide.o;

/* loaded from: classes.dex */
public final class c extends o {
    @Override // com.bumptech.glide.o
    public final l k(Class cls) {
        return new l(this.f6893k, this, cls, this.f6894l);
    }

    @Override // com.bumptech.glide.o
    public final l l() {
        return (b) super.l();
    }

    @Override // com.bumptech.glide.o
    public final l m() {
        return (b) k(Drawable.class);
    }

    @Override // com.bumptech.glide.o
    public final l q(Uri uri) {
        return (b) super.q(uri);
    }

    @Override // com.bumptech.glide.o
    public final l r(Integer num) {
        return (b) super.r(num);
    }

    @Override // com.bumptech.glide.o
    public final l s(String str) {
        return (b) super.s(str);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.luutinhit.launcherios.a, o1.a] */
    @Override // com.bumptech.glide.o
    public final void v(o1.e eVar) {
        if (eVar instanceof a) {
            super.v(eVar);
        } else {
            super.v(new o1.a().M(eVar));
        }
    }
}
