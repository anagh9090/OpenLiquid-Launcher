package com.luutinhit.launcherios.themestudio;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.KeyEvent;
import android.widget.Toast;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20504k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f20505l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f20506m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f20507n;

    public /* synthetic */ n(KeyEvent.Callback callback, Object obj, boolean z5, int i6) {
        this.f20504k = i6;
        this.f20506m = callback;
        this.f20507n = obj;
        this.f20505l = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6;
        switch (this.f20504k) {
            case 0:
                ThemeStudioActivity themeStudioActivity = (ThemeStudioActivity) this.f20506m;
                Context context = (Context) this.f20507n;
                boolean z5 = this.f20505l;
                if (!themeStudioActivity.f20420N) {
                    if (z5) {
                        i6 = R.string.theme_studio_backup_success;
                    } else {
                        i6 = R.string.theme_studio_backup_failed;
                    }
                    Toast.makeText(context, i6, 0).show();
                    return;
                }
                return;
            default:
                n3.j jVar = (n3.j) this.f20506m;
                jVar.f23194n1 = null;
                if (jVar.f23161P0 && jVar.getParent() != null && !jVar.w1) {
                    ValueAnimator valueAnimator = jVar.h1;
                    ValueAnimator valueAnimator2 = (ValueAnimator) this.f20507n;
                    if (valueAnimator == valueAnimator2) {
                        if (this.f20505l) {
                            jVar.l0(0.0f, 0.0f, 0.0f);
                            jVar.setAlpha(0.0f);
                        }
                        valueAnimator2.start();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
