package S2;

import android.content.Intent;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes.dex */
public final class l implements d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3085a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3086b;

    public /* synthetic */ l(int i6, Object obj) {
        this.f3085a = i6;
        this.f3086b = obj;
    }

    @Override // S2.c
    public final void a(h hVar) {
        switch (this.f3085a) {
            case 0:
                return;
            default:
                if (hVar.f3066d == 1) {
                    Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent.setType("image/*");
                    intent.addCategory("android.intent.category.OPENABLE");
                    ((T3.g) this.f3086b).b(intent, 0);
                    return;
                }
                return;
        }
    }

    @Override // S2.c
    public final void b(h hVar) {
        switch (this.f3085a) {
            case 0:
                ((ViewPager) this.f3086b).setCurrentItem(hVar.f3066d);
                return;
            default:
                int i6 = hVar.f3066d;
                T3.g gVar = (T3.g) this.f3086b;
                if (i6 == 1) {
                    Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent.setType("image/*");
                    intent.addCategory("android.intent.category.OPENABLE");
                    gVar.b(intent, 0);
                    return;
                }
                gVar.f3309d0.putInt("default_picture", 0);
                gVar.f3309d0.apply();
                gVar.f3308c0 = 0;
                return;
        }
    }

    private final void c(h hVar) {
    }
}
