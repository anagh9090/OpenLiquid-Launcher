package t3;

import com.luutinhit.launcher6.Launcher;

/* renamed from: t3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2132b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f24120k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f24121l;

    public /* synthetic */ RunnableC2132b(int i6, Object obj) {
        this.f24120k = i6;
        this.f24121l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24120k) {
            case 0:
                C2133c c2133c = (C2133c) this.f24121l;
                c2133c.f24134i = null;
                SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = c2133c.f24127F;
                if (sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24153P0 && sharedPreferencesOnSharedPreferenceChangeListenerC2135e.isAttachedToWindow() && !c2133c.f24137l) {
                    c2133c.k(0.0f, 1.0f, 368L, c2133c.f24128a);
                    return;
                }
                return;
            case 1:
                super/*android.view.View*/.setVisibility(8);
                return;
            default:
                ((Launcher) this.f24121l).updateLiquidGlassBackdrop();
                return;
        }
    }
}
