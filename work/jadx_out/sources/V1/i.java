package V1;

import android.os.Looper;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3706a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f3707b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Object f3708c;

    public i(Looper looper, m2.h hVar, String str) {
        this.f3706a = new T0.b(looper);
        this.f3707b = hVar;
        W1.w.c(str);
        this.f3708c = new g(hVar, str);
    }

    public i(androidx.emoji2.text.h hVar) {
        this.f3706a = hVar;
    }
}
