package U3;

import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;

/* loaded from: classes.dex */
public class g extends WallpaperService.Engine {

    /* renamed from: k, reason: collision with root package name */
    public f f3579k;

    /* renamed from: l, reason: collision with root package name */
    public a f3580l;

    /* renamed from: m, reason: collision with root package name */
    public c f3581m;

    /* renamed from: n, reason: collision with root package name */
    public d f3582n;

    /* renamed from: o, reason: collision with root package name */
    public int f3583o;

    public final void a() {
        f fVar = this.f3579k;
        synchronized (fVar.f3563k) {
            fVar.f3571s = true;
            fVar.f3563k.notifyAll();
        }
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public void onDestroy() {
        super.onDestroy();
        f fVar = this.f3579k;
        synchronized (fVar.f3563k) {
            fVar.f3565m = true;
            fVar.f3563k.notifyAll();
        }
        try {
            fVar.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onSurfaceChanged(SurfaceHolder surfaceHolder, int i6, int i7, int i8) {
        f fVar = this.f3579k;
        synchronized (fVar.f3563k) {
            fVar.f3575w = i7;
            fVar.f3576x = i8;
            fVar.f3570r = true;
            fVar.f3563k.notifyAll();
        }
        super.onSurfaceChanged(surfaceHolder, i6, i7, i8);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onSurfaceCreated(SurfaceHolder surfaceHolder) {
        f fVar = this.f3579k;
        fVar.f3564l = surfaceHolder;
        synchronized (fVar.f3563k) {
            fVar.f3572t = true;
            fVar.f3563k.notifyAll();
        }
        super.onSurfaceCreated(surfaceHolder);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public final void onSurfaceDestroyed(SurfaceHolder surfaceHolder) {
        f fVar = this.f3579k;
        synchronized (fVar.f3563k) {
            fVar.f3572t = false;
            fVar.f3563k.notifyAll();
            while (!fVar.f3573u && fVar.isAlive() && !fVar.f3565m) {
                try {
                    fVar.f3563k.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        super.onSurfaceDestroyed(surfaceHolder);
    }

    @Override // android.service.wallpaper.WallpaperService.Engine
    public void onVisibilityChanged(boolean z5) {
        if (z5) {
            f fVar = this.f3579k;
            synchronized (fVar.f3563k) {
                fVar.f3571s = false;
                fVar.f3578z = true;
                fVar.f3563k.notifyAll();
            }
        } else {
            a();
        }
        super.onVisibilityChanged(z5);
    }
}
