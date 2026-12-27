package G3;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import com.luutinhit.launcherios.cropper.CropImageActivity;
import com.luutinhit.launcherios.cropper.CropImageView;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class b extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f1285a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f1286b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f1287c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f1288d;
    public final float[] e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1289f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1290h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f1291i;

    /* renamed from: j, reason: collision with root package name */
    public final int f1292j;

    /* renamed from: k, reason: collision with root package name */
    public final int f1293k;

    /* renamed from: l, reason: collision with root package name */
    public final int f1294l;

    /* renamed from: m, reason: collision with root package name */
    public final int f1295m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f1296n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f1297o;

    /* renamed from: p, reason: collision with root package name */
    public final int f1298p;

    /* renamed from: q, reason: collision with root package name */
    public final Uri f1299q;

    /* renamed from: r, reason: collision with root package name */
    public final Bitmap.CompressFormat f1300r;

    /* renamed from: s, reason: collision with root package name */
    public final int f1301s;

    public b(CropImageView cropImageView, Bitmap bitmap, float[] fArr, int i6, boolean z5, int i7, int i8, int i9, int i10, boolean z6, boolean z7, int i11, Uri uri, Bitmap.CompressFormat compressFormat, int i12) {
        this.f1285a = new WeakReference(cropImageView);
        this.f1288d = cropImageView.getContext();
        this.f1286b = bitmap;
        this.e = fArr;
        this.f1287c = null;
        this.f1289f = i6;
        this.f1291i = z5;
        this.f1292j = i7;
        this.f1293k = i8;
        this.f1294l = i9;
        this.f1295m = i10;
        this.f1296n = z6;
        this.f1297o = z7;
        this.f1298p = i11;
        this.f1299q = uri;
        this.f1300r = compressFormat;
        this.f1301s = i12;
        this.g = 0;
        this.f1290h = 0;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        e f6;
        try {
            OutputStream outputStream = null;
            if (isCancelled()) {
                return null;
            }
            Uri uri = this.f1287c;
            if (uri != null) {
                f6 = f.d(this.f1288d, uri, this.e, this.f1289f, this.g, this.f1290h, this.f1291i, this.f1292j, this.f1293k, this.f1294l, this.f1295m, this.f1296n, this.f1297o);
            } else {
                Bitmap bitmap = this.f1286b;
                if (bitmap != null) {
                    f6 = f.f(bitmap, this.e, this.f1289f, this.f1291i, this.f1292j, this.f1293k, this.f1296n, this.f1297o);
                } else {
                    return new a((Bitmap) null, 1);
                }
            }
            int i6 = f6.f1311b;
            Bitmap r5 = f.r(f6.f1310a, this.f1294l, this.f1295m, this.f1298p);
            Uri uri2 = this.f1299q;
            if (uri2 == null) {
                return new a(r5, i6);
            }
            Context context = this.f1288d;
            Bitmap.CompressFormat compressFormat = this.f1300r;
            int i7 = this.f1301s;
            try {
                outputStream = context.getContentResolver().openOutputStream(uri2);
                r5.compress(compressFormat, i7, outputStream);
                f.c(outputStream);
                r5.recycle();
                return new a(uri2, i6);
            } catch (Throwable th) {
                f.c(outputStream);
                throw th;
            }
        } catch (Exception e) {
            return new a(e);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        CropImageView cropImageView;
        a aVar = (a) obj;
        if (aVar != null) {
            if (!isCancelled() && (cropImageView = (CropImageView) this.f1285a.get()) != null) {
                cropImageView.f20122S = null;
                cropImageView.g();
                m mVar = cropImageView.f20111H;
                if (mVar != null) {
                    cropImageView.getCropPoints();
                    cropImageView.getCropRect();
                    cropImageView.getWholeImageRect();
                    cropImageView.getRotatedDegrees();
                    ((CropImageActivity) mVar).L(aVar.f1282b, aVar.f1283c, aVar.f1284d);
                    return;
                }
                return;
            }
            Bitmap bitmap = aVar.f1281a;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    public b(CropImageView cropImageView, Uri uri, float[] fArr, int i6, int i7, int i8, boolean z5, int i9, int i10, int i11, int i12, boolean z6, boolean z7, int i13, Uri uri2, Bitmap.CompressFormat compressFormat, int i14) {
        this.f1285a = new WeakReference(cropImageView);
        this.f1288d = cropImageView.getContext();
        this.f1287c = uri;
        this.e = fArr;
        this.f1289f = i6;
        this.f1291i = z5;
        this.f1292j = i9;
        this.f1293k = i10;
        this.g = i7;
        this.f1290h = i8;
        this.f1294l = i11;
        this.f1295m = i12;
        this.f1296n = z6;
        this.f1297o = z7;
        this.f1298p = i13;
        this.f1299q = uri2;
        this.f1300r = compressFormat;
        this.f1301s = i14;
        this.f1286b = null;
    }
}
