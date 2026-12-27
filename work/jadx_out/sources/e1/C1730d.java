package e1;

import X0.i;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import d1.r;
import d1.s;

/* renamed from: e1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1730d implements s {

    /* renamed from: a, reason: collision with root package name */
    public final Context f21275a;

    /* renamed from: b, reason: collision with root package name */
    public final s f21276b;

    /* renamed from: c, reason: collision with root package name */
    public final s f21277c;

    /* renamed from: d, reason: collision with root package name */
    public final Class f21278d;

    public C1730d(Context context, s sVar, s sVar2, Class cls) {
        this.f21275a = context.getApplicationContext();
        this.f21276b = sVar;
        this.f21277c = sVar2;
        this.f21278d = cls;
    }

    @Override // d1.s
    public final r a(Object obj, int i6, int i7, i iVar) {
        Uri uri = (Uri) obj;
        return new r(new r1.d(uri), new C1729c(this.f21275a, this.f21276b, this.f21277c, uri, i6, i7, iVar, this.f21278d));
    }

    @Override // d1.s
    public final boolean b(Object obj) {
        Uri uri = (Uri) obj;
        if (Build.VERSION.SDK_INT >= 29 && com.bumptech.glide.d.G(uri)) {
            return true;
        }
        return false;
    }
}
