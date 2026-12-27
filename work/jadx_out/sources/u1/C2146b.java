package u1;

import B1.C0023j;
import B1.C0031n;
import B1.C0035p;
import B1.F;
import W1.w;
import android.content.Context;
import com.google.android.gms.internal.ads.BinderC1479ya;

/* renamed from: u1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2146b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f24260a;

    /* renamed from: b, reason: collision with root package name */
    public final F f24261b;

    public C2146b(Context context, String str) {
        w.f(context, "context cannot be null");
        C0031n c0031n = C0035p.f435f.f437b;
        BinderC1479ya binderC1479ya = new BinderC1479ya();
        c0031n.getClass();
        F f6 = (F) new C0023j(c0031n, context, str, binderC1479ya).d(context, false);
        this.f24260a = context;
        this.f24261b = f6;
    }
}
