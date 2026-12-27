package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Looper;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class M0 {

    /* renamed from: h, reason: collision with root package name */
    public static final RectF f17167h = new RectF();

    /* renamed from: i, reason: collision with root package name */
    public static final Paint f17168i = new Paint(1);

    /* renamed from: j, reason: collision with root package name */
    public static float f17169j = 10.0f;

    /* renamed from: k, reason: collision with root package name */
    public static int f17170k = -1;

    /* renamed from: l, reason: collision with root package name */
    public static int f17171l = -1;

    /* renamed from: m, reason: collision with root package name */
    public static int f17172m = -1;

    /* renamed from: a, reason: collision with root package name */
    public int f17173a;

    /* renamed from: b, reason: collision with root package name */
    public int f17174b;

    /* renamed from: c, reason: collision with root package name */
    public CellLayout f17175c;

    /* renamed from: d, reason: collision with root package name */
    public float f17176d;
    public final FolderIcon e;

    /* renamed from: f, reason: collision with root package name */
    public ValueAnimator f17177f;
    public ValueAnimator g;

    public M0(Launcher launcher, FolderIcon folderIcon) {
        int i6;
        this.e = folderIcon;
        Resources resources = launcher.getResources();
        if (FolderIcon.f16881n1) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                int i7 = launcher.getDeviceProfile().f17782M;
                f17170k = i7;
                FolderIcon.f16883p1 = i7;
                FolderIcon.f16882o1 = i7 / 15;
                int i8 = FolderIcon.f16882o1;
                f17171l = i8;
                f17172m = f17170k - (i8 * 6);
                Paint paint = f17168i;
                if (launcher.isDarkMode) {
                    i6 = 1493172224;
                } else {
                    i6 = -2132877602;
                }
                paint.setColor(i6);
                f17169j = resources.getDimensionPixelSize(R.dimen.icon_round_corner);
                FolderIcon.f16881n1 = false;
                return;
            }
            throw new RuntimeException("FolderRingAnimator loading drawables on non-UI thread " + Thread.currentThread());
        }
    }

    public final void a() {
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator b2 = S1.b(0.0f, 1.0f);
        this.f17177f = b2;
        b2.setDuration(100L);
        this.f17177f.addUpdateListener(new C1566e(5, this));
        this.f17177f.addListener(new L0(this, 0));
        this.f17177f.start();
    }

    public final void b() {
        int i6 = 1;
        ValueAnimator valueAnimator = this.f17177f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator b2 = S1.b(0.0f, 1.0f);
        this.g = b2;
        b2.setDuration(100L);
        this.g.addUpdateListener(new D3.c(f17170k, i6, this));
        this.g.addListener(new L0(this, i6));
        this.g.start();
    }
}
