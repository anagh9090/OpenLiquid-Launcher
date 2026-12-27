package C0;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class b implements Drawable.Callback {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f664k = 1;

    /* renamed from: l, reason: collision with root package name */
    public Object f665l;

    public /* synthetic */ b() {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.f664k) {
            case 0:
                ((e) this.f665l).invalidateSelf();
                return;
            default:
                return;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        switch (this.f664k) {
            case 0:
                ((e) this.f665l).scheduleSelf(runnable, j6);
                return;
            default:
                Drawable.Callback callback = (Drawable.Callback) this.f665l;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j6);
                    return;
                }
                return;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.f664k) {
            case 0:
                ((e) this.f665l).unscheduleSelf(runnable);
                return;
            default:
                Drawable.Callback callback = (Drawable.Callback) this.f665l;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    return;
                }
                return;
        }
    }

    public b(e eVar) {
        this.f665l = eVar;
    }

    private final void a(Drawable drawable) {
    }
}
