package S3;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.OverScroller;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.util.overscroll.OverScrollLayout;
import com.luutinhit.launcherios.searchview.SearchViewLayout;
import com.luutinhit.launcherios.wallpaper.WallpaperCropView;
import w3.W;
import x3.RunnableC2237e;

/* loaded from: classes.dex */
public final class a extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3087a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3088b;

    public /* synthetic */ a(int i6, Object obj) {
        this.f3087a = i6;
        this.f3088b = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        float f6;
        switch (this.f3087a) {
            case 0:
                WallpaperCropView wallpaperCropView = (WallpaperCropView) this.f3088b;
                Bitmap bitmap = wallpaperCropView.f20736r;
                if (bitmap != null && !bitmap.isRecycled()) {
                    if (wallpaperCropView.getCurrentZoomFactor() > 1.35f) {
                        f6 = 1.0f;
                    } else {
                        f6 = 2.0f;
                    }
                    WallpaperCropView.a(wallpaperCropView, f6, motionEvent.getX(), motionEvent.getY());
                    return true;
                }
                return false;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        switch (this.f3087a) {
            case 0:
                int i6 = WallpaperCropView.f20721H;
                WallpaperCropView wallpaperCropView = (WallpaperCropView) this.f3088b;
                wallpaperCropView.h();
                wallpaperCropView.c();
                return true;
            case 1:
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        RunnableC2237e runnableC2237e;
        boolean z9;
        OverScroller overScroller;
        switch (this.f3087a) {
            case 0:
                WallpaperCropView wallpaperCropView = (WallpaperCropView) this.f3088b;
                Bitmap bitmap = wallpaperCropView.f20736r;
                if (bitmap == null || bitmap.isRecycled() || wallpaperCropView.f20744z) {
                    return false;
                }
                int round = Math.round(f6);
                int round2 = Math.round(f7);
                int width = wallpaperCropView.getWidth();
                int height = wallpaperCropView.getHeight();
                if (width > 0 && height > 0 && wallpaperCropView.f20737s > 0 && wallpaperCropView.f20738t > 0) {
                    Matrix matrix = wallpaperCropView.f20729k;
                    float[] fArr = wallpaperCropView.f20730l;
                    matrix.getValues(fArr);
                    float f8 = fArr[0];
                    int round3 = Math.round(fArr[2]);
                    int round4 = Math.round(fArr[5]);
                    int round5 = Math.round(wallpaperCropView.f20737s * f8);
                    int round6 = Math.round(wallpaperCropView.f20738t * f8);
                    int min = Math.min(0, width - round5);
                    int min2 = Math.min(0, height - round6);
                    if (min != 0 || min2 != 0) {
                        OverScroller overScroller2 = wallpaperCropView.f20732n;
                        overScroller2.forceFinished(true);
                        wallpaperCropView.f20741w = round3;
                        wallpaperCropView.f20742x = round4;
                        overScroller2.fling(round3, round4, round, round2, min, 0, min2, 0);
                        wallpaperCropView.f20743y = true;
                        A3.h hVar = wallpaperCropView.f20728G;
                        wallpaperCropView.removeCallbacks(hVar);
                        wallpaperCropView.postOnAnimation(hVar);
                    }
                }
                return true;
            case 1:
                W w5 = (W) this.f3088b;
                SearchViewLayout searchViewLayout = w5.f24715m;
                if (searchViewLayout != null && searchViewLayout.f20355k == L3.f.f2063k) {
                    float y5 = motionEvent2.getY() - motionEvent.getY();
                    if (Math.abs(w5.f24711i) <= w5.f24706b || f7 <= w5.f24707c || y5 <= 0.0f) {
                        return true;
                    }
                    w5.f(f7);
                    return true;
                }
                return false;
            default:
                OverScrollLayout overScrollLayout = (OverScrollLayout) this.f3088b;
                z5 = overScrollLayout.isOverScrollTop;
                if (!z5) {
                    z6 = overScrollLayout.isOverScrollBottom;
                    if (!z6) {
                        z7 = overScrollLayout.isOverScrollLeft;
                        if (!z7) {
                            z8 = overScrollLayout.isOverScrollRight;
                            if (!z8) {
                                runnableC2237e = overScrollLayout.flingRunnable;
                                runnableC2237e.f25033k = false;
                                OverScrollLayout overScrollLayout2 = runnableC2237e.f25035m;
                                z9 = overScrollLayout2.canOverScrollVertical;
                                if (z9) {
                                    f6 = f7;
                                }
                                overScroller = overScrollLayout2.flingScroller;
                                overScroller.fling(0, 0, 0, (int) (f6 * 3.0f), 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                overScrollLayout2.postDelayed(runnableC2237e, 10L);
                            }
                        }
                    }
                }
                return false;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f6, float f7) {
        SearchViewLayout c6;
        switch (this.f3087a) {
            case 0:
                WallpaperCropView wallpaperCropView = (WallpaperCropView) this.f3088b;
                Bitmap bitmap = wallpaperCropView.f20736r;
                if (bitmap != null && !bitmap.isRecycled() && !wallpaperCropView.f20744z && motionEvent2.getPointerCount() <= 1) {
                    wallpaperCropView.f20729k.postTranslate(-f6, -f7);
                    wallpaperCropView.d();
                    wallpaperCropView.g();
                    wallpaperCropView.invalidate();
                    return true;
                }
                return false;
            case 1:
                W w5 = (W) this.f3088b;
                if (w5.e) {
                    return false;
                }
                boolean z5 = w5.f24708d;
                Launcher launcher = w5.f24714l;
                if (z5) {
                    float f8 = w5.f24711i + f7;
                    w5.f24711i = f8;
                    float min = Math.min(1.0f, (1.0f - Math.min(W.f24704r.getInterpolation(0.39f), 0.9f)) * Math.abs(f8 / w5.f24710h));
                    float min2 = (1.0f - Math.min(W.f24703q.getInterpolation(0.39f), 0.9f)) * w5.f24711i;
                    SearchViewLayout searchViewLayout = w5.f24715m;
                    if (searchViewLayout != null && searchViewLayout.f20355k == L3.f.f2063k) {
                        searchViewLayout.setAlpha(min);
                        w5.f24715m.setTranslationY(-min2);
                        if (w5.f24716n) {
                            w5.g(min);
                        } else {
                            launcher.showFolderBlurBackground(min);
                        }
                        return true;
                    }
                    return super.onScroll(motionEvent, motionEvent2, f6, f7);
                }
                if (w5.d()) {
                    w5.e = true;
                    return false;
                }
                float x2 = motionEvent2.getX() - w5.f24709f;
                float y5 = motionEvent2.getY() - w5.g;
                float abs = Math.abs(x2);
                float abs2 = Math.abs(y5);
                float f9 = w5.f24706b;
                if (abs > f9 && abs >= abs2) {
                    w5.e = true;
                    return false;
                }
                if (y5 > f9 && abs2 > abs && abs < f9 * 1.5f && f7 < 0.0f && (c6 = w5.c()) != null && c6.f20355k == L3.f.f2066n) {
                    w5.f24708d = true;
                    Workspace workspace = launcher.getWorkspace();
                    if (workspace != null) {
                        workspace.k0();
                    }
                    c6.J();
                    return true;
                }
                return super.onScroll(motionEvent, motionEvent2, f6, f7);
            default:
                return super.onScroll(motionEvent, motionEvent2, f6, f7);
        }
    }
}
