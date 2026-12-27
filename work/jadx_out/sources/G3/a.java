package G3;

import android.graphics.Bitmap;
import android.net.Uri;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f1281a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f1282b;

    /* renamed from: c, reason: collision with root package name */
    public final Exception f1283c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1284d;

    public a(Bitmap bitmap, int i6) {
        this.f1281a = bitmap;
        this.f1282b = null;
        this.f1283c = null;
        this.f1284d = i6;
    }

    public a(Uri uri, int i6) {
        this.f1281a = null;
        this.f1282b = uri;
        this.f1283c = null;
        this.f1284d = i6;
    }

    public a(Exception exc) {
        this.f1281a = null;
        this.f1282b = null;
        this.f1283c = exc;
        this.f1284d = 1;
    }
}
