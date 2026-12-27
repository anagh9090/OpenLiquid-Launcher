package G3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.AsyncTask;
import com.luutinhit.launcherios.cropper.CropImageActivity;
import com.luutinhit.launcherios.cropper.CropImageView;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class d extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f1306a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f1307b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f1308c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1309d;
    public final int e;

    public d(CropImageView cropImageView, Uri uri) {
        double d6;
        this.f1307b = uri;
        this.f1306a = new WeakReference(cropImageView);
        this.f1308c = cropImageView.getContext();
        float f6 = cropImageView.getResources().getDisplayMetrics().density;
        if (f6 > 1.0f) {
            d6 = 1.0f / f6;
        } else {
            d6 = 1.0d;
        }
        this.f1309d = (int) (r5.widthPixels * d6);
        this.e = (int) (r5.heightPixels * d6);
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        e eVar;
        Context context = this.f1308c;
        Uri uri = this.f1307b;
        try {
            a0.g gVar = null;
            if (!isCancelled()) {
                e j6 = f.j(context, uri, this.f1309d, this.e);
                if (!isCancelled()) {
                    Bitmap bitmap = j6.f1310a;
                    try {
                        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
                        if (openInputStream != null) {
                            a0.g gVar2 = new a0.g(openInputStream);
                            try {
                                openInputStream.close();
                            } catch (Exception unused) {
                            }
                            gVar = gVar2;
                        }
                    } catch (Exception unused2) {
                    }
                    int i6 = 0;
                    if (gVar != null) {
                        int c6 = gVar.c();
                        if (c6 != 3) {
                            if (c6 != 6) {
                                if (c6 == 8) {
                                    i6 = 270;
                                }
                            } else {
                                i6 = 90;
                            }
                        } else {
                            i6 = 180;
                        }
                        eVar = new e(bitmap, i6);
                    } else {
                        eVar = new e(bitmap, 0);
                    }
                    return new c(uri, eVar.f1310a, j6.f1311b, eVar.f1311b);
                }
            }
            return null;
        } catch (Exception e) {
            return new c(uri, e);
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        CropImageView cropImageView;
        c cVar = (c) obj;
        if (cVar != null) {
            if (!isCancelled() && (cropImageView = (CropImageView) this.f1306a.get()) != null) {
                cropImageView.f20121R = null;
                cropImageView.g();
                Exception exc = cVar.e;
                if (exc == null) {
                    int i6 = cVar.f1305d;
                    cropImageView.f20132t = i6;
                    cropImageView.e(cVar.f1303b, 0, cVar.f1302a, cVar.f1304c, i6);
                }
                q qVar = cropImageView.f20110G;
                if (qVar != null) {
                    CropImageActivity cropImageActivity = (CropImageActivity) qVar;
                    if (exc == null) {
                        Rect rect = cropImageActivity.f20102M.f1358W;
                        if (rect != null) {
                            cropImageActivity.f20100K.setCropRect(rect);
                        }
                        int i7 = cropImageActivity.f20102M.f1359X;
                        if (i7 > -1) {
                            cropImageActivity.f20100K.setRotatedDegrees(i7);
                            return;
                        }
                        return;
                    }
                    cropImageActivity.L(null, exc, 1);
                    return;
                }
                return;
            }
            Bitmap bitmap = cVar.f1303b;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }
}
