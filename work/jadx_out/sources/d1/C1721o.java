package d1;

import android.content.Context;
import android.net.Uri;
import g1.C1751D;

/* renamed from: d1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1721o implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21080a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f21081b;

    public C1721o(Context context, int i6) {
        this.f21080a = i6;
        switch (i6) {
            case 1:
                this.f21081b = context.getApplicationContext();
                return;
            case 2:
                this.f21081b = context.getApplicationContext();
                return;
            default:
                this.f21081b = context;
                return;
        }
    }

    @Override // d1.s
    public final r a(Object obj, int i6, int i7, X0.i iVar) {
        Long l2;
        switch (this.f21080a) {
            case 0:
                Uri uri = (Uri) obj;
                return new r(new r1.d(uri), new C1720n(0, this.f21081b, uri));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i6 != Integer.MIN_VALUE && i7 != Integer.MIN_VALUE && i6 <= 512 && i7 <= 384) {
                    r1.d dVar = new r1.d(uri2);
                    Context context = this.f21081b;
                    return new r(dVar, Y0.b.e(context, uri2, new Y0.a(context.getContentResolver(), 0)));
                }
                return null;
            default:
                Uri uri3 = (Uri) obj;
                if (i6 != Integer.MIN_VALUE && i7 != Integer.MIN_VALUE && i6 <= 512 && i7 <= 384 && (l2 = (Long) iVar.c(C1751D.f21430d)) != null && l2.longValue() == -1) {
                    r1.d dVar2 = new r1.d(uri3);
                    Context context2 = this.f21081b;
                    return new r(dVar2, Y0.b.e(context2, uri3, new Y0.a(context2.getContentResolver(), 1)));
                }
                return null;
        }
    }

    @Override // d1.s
    public final boolean b(Object obj) {
        switch (this.f21080a) {
            case 0:
                return com.bumptech.glide.d.G((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                if (com.bumptech.glide.d.G(uri) && !uri.getPathSegments().contains("video")) {
                    return true;
                }
                return false;
            default:
                Uri uri2 = (Uri) obj;
                if (com.bumptech.glide.d.G(uri2) && uri2.getPathSegments().contains("video")) {
                    return true;
                }
                return false;
        }
    }
}
