package w3;

import android.app.WallpaperManager;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.SystemClock;
import android.view.animation.DecelerateInterpolator;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.T1;
import l3.C1893f;
import t3.RunnableC2132b;

/* loaded from: classes.dex */
public final class n0 extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final DecelerateInterpolator f24840a;

    /* renamed from: b, reason: collision with root package name */
    public final WallpaperManager f24841b;

    /* renamed from: c, reason: collision with root package name */
    public float f24842c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f24843d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public float f24844f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f24845h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f24846i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(Context context) {
        super(j0.f24792d.getLooper());
        if (j0.f24792d == null) {
            HandlerThread handlerThread = new HandlerThread("UiThreadHelper", -2);
            j0.f24792d = handlerThread;
            handlerThread.start();
        }
        this.f24842c = 0.5f;
        this.f24846i = true;
        this.f24840a = new DecelerateInterpolator(1.5f);
        this.f24841b = WallpaperManager.getInstance(context);
    }

    public final void a(IBinder iBinder) {
        Launcher launcher;
        C1893f blurWallpaperProvider;
        int i6;
        try {
            this.f24841b.setWallpaperOffsets(iBinder, this.f24842c, 0.5f);
            T1 t12 = T1.f17364j;
            if (t12 != null) {
                launcher = t12.d();
            } else {
                launcher = null;
            }
            if (launcher != null && !launcher.isDestroyed() && (blurWallpaperProvider = launcher.getBlurWallpaperProvider()) != null) {
                float max = Math.max(0.0f, Math.min(1.0f, this.f24842c));
                blurWallpaperProvider.f22322n = max;
                int i7 = blurWallpaperProvider.e.widthPixels;
                int i8 = 0;
                if (i7 > 0) {
                    i6 = Math.max(0, blurWallpaperProvider.f22318j - i7);
                } else {
                    i6 = 0;
                }
                if (i6 > 0) {
                    i8 = -Math.round(i6 * max);
                }
                if (i8 != blurWallpaperProvider.f22320l) {
                    blurWallpaperProvider.f22320l = i8;
                    launcher.runOnUiThread(new RunnableC2132b(2, launcher));
                }
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0088  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        float f6;
        float f7;
        IBinder iBinder = (IBinder) message.obj;
        if (iBinder != null) {
            int i6 = message.what;
            WallpaperManager wallpaperManager = this.f24841b;
            boolean z5 = true;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (i6 == 5) {
                                if (Float.compare(this.f24842c, this.g) != 0) {
                                    this.f24842c = this.g;
                                    a(iBinder);
                                }
                                this.f24843d = false;
                                return;
                            }
                            return;
                        }
                        if (message.arg1 > 1) {
                            f7 = 1.0f / (r12 - 1);
                        } else {
                            f7 = 1.0f;
                        }
                        this.f24845h = f7;
                        this.f24846i = false;
                        wallpaperManager.setWallpaperOffsetSteps(f7, 1.0f);
                        return;
                    }
                    f6 = this.f24842c;
                    if (!this.f24843d) {
                        long uptimeMillis = SystemClock.uptimeMillis() - this.e;
                        float interpolation = this.f24840a.getInterpolation(((float) uptimeMillis) / 250.0f);
                        float f8 = this.f24844f;
                        this.f24842c = a0.a(this.g, f8, interpolation, f8);
                        if (uptimeMillis >= 250) {
                            z5 = false;
                        }
                        this.f24843d = z5;
                    } else {
                        this.f24842c = this.g;
                    }
                    if (Float.compare(this.f24842c, f6) != 0) {
                        a(iBinder);
                        if (this.f24846i) {
                            float f9 = this.f24845h;
                            if (f9 > 0.0f) {
                                wallpaperManager.setWallpaperOffsetSteps(f9, 1.0f);
                                this.f24846i = false;
                            }
                        }
                    }
                    if (!this.f24843d) {
                        Message.obtain(this, 3, iBinder).sendToTarget();
                        return;
                    }
                    return;
                }
            } else {
                this.f24843d = true;
                this.f24844f = this.f24842c;
                this.e = message.getWhen();
            }
            this.g = message.arg1 / message.arg2;
            f6 = this.f24842c;
            if (!this.f24843d) {
            }
            if (Float.compare(this.f24842c, f6) != 0) {
            }
            if (!this.f24843d) {
            }
        }
    }
}
