package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Base64;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.f5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0634f5 extends AbstractCallableC1159r5 {

    /* renamed from: s, reason: collision with root package name */
    public static final O4 f12097s = new O4(9);

    /* renamed from: r, reason: collision with root package name */
    public final Context f12098r;

    public C0634f5(X4 x42, C0677g4 c0677g4, int i6, Context context) {
        super(x42, "LYoHKR17UvbUNibqKPKJklawQJNaw1zk7CnhZAC68YBTzC7x4MYQVXp9Sihs98Ok", "ngqbGKXcQCvq0ft27xRzOzNoEVN+ei+Vq2+CNx9QQMc=", c0677g4, i6, 29);
        this.f12098r = context;
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    public final void a() {
        C0677g4 c0677g4 = this.f13926n;
        c0677g4.e();
        C1115q4.L0((C1115q4) c0677g4.f8546l, "E");
        AtomicReference c6 = f12097s.c(this.f12098r.getPackageName());
        if (c6.get() == null) {
            synchronized (c6) {
                try {
                    if (c6.get() == null) {
                        c6.set((String) this.f13927o.invoke(null, this.f12098r));
                    }
                } finally {
                }
            }
        }
        String str = (String) c6.get();
        synchronized (this.f13926n) {
            C0677g4 c0677g42 = this.f13926n;
            String encodeToString = Base64.encodeToString(str.getBytes(), 11);
            c0677g42.e();
            C1115q4.L0((C1115q4) c0677g42.f8546l, encodeToString);
        }
    }
}
