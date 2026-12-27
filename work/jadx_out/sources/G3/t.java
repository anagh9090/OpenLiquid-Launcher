package G3;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.luutinhit.launcherios.cropper.CropOverlayView;
import com.luutinhit.launcherios.wallpaper.WallpaperCropView;

/* loaded from: classes.dex */
public final class t extends ScaleGestureDetector.SimpleOnScaleGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1393a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1394b;

    public /* synthetic */ t(int i6, View view) {
        this.f1393a = i6;
        this.f1394b = view;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        switch (this.f1393a) {
            case 0:
                CropOverlayView cropOverlayView = (CropOverlayView) this.f1394b;
                RectF a6 = cropOverlayView.f20154m.a();
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                float currentSpanY = scaleGestureDetector.getCurrentSpanY() / 2.0f;
                float currentSpanX = scaleGestureDetector.getCurrentSpanX() / 2.0f;
                float f6 = focusY - currentSpanY;
                float f7 = focusX - currentSpanX;
                float f8 = focusX + currentSpanX;
                float f9 = focusY + currentSpanY;
                if (f7 < f8 && f6 <= f9 && f7 >= 0.0f) {
                    u uVar = cropOverlayView.f20154m;
                    if (f8 <= Math.min(uVar.e, uVar.f1401i / uVar.f1403k) && f6 >= 0.0f && f9 <= Math.min(uVar.f1399f, uVar.f1402j / uVar.f1404l)) {
                        a6.set(f7, f6, f8, f9);
                        uVar.f1395a.set(a6);
                        cropOverlayView.invalidate();
                        return true;
                    }
                    return true;
                }
                return true;
            default:
                WallpaperCropView wallpaperCropView = (WallpaperCropView) this.f1394b;
                Bitmap bitmap = wallpaperCropView.f20736r;
                if (bitmap != null && !bitmap.isRecycled()) {
                    float b2 = WallpaperCropView.b(wallpaperCropView);
                    float f10 = wallpaperCropView.f20739u;
                    float max = Math.max(f10 * 1.0f, Math.min(f10 * 4.0f, scaleGestureDetector.getScaleFactor() * b2)) / Math.max(1.0E-4f, b2);
                    if (Math.abs(max - 1.0f) > 1.0E-4f) {
                        wallpaperCropView.f20729k.postScale(max, max, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                        wallpaperCropView.d();
                        wallpaperCropView.g();
                        wallpaperCropView.invalidate();
                    }
                    return true;
                }
                return false;
        }
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        switch (this.f1393a) {
            case 1:
                int i6 = WallpaperCropView.f20721H;
                WallpaperCropView wallpaperCropView = (WallpaperCropView) this.f1394b;
                wallpaperCropView.h();
                wallpaperCropView.c();
                wallpaperCropView.f20744z = true;
                return true;
            default:
                return super.onScaleBegin(scaleGestureDetector);
        }
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        switch (this.f1393a) {
            case 1:
                WallpaperCropView wallpaperCropView = (WallpaperCropView) this.f1394b;
                wallpaperCropView.f20744z = false;
                wallpaperCropView.g();
                return;
            default:
                super.onScaleEnd(scaleGestureDetector);
                return;
        }
    }
}
