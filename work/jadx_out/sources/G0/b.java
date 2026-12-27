package G0;

import O.S;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsAppStyle;
import java.util.Locale;
import java.util.WeakHashMap;
import r0.AbstractC2057L;

/* loaded from: classes.dex */
public final class b extends i {

    /* renamed from: a, reason: collision with root package name */
    public final h f1252a;

    /* renamed from: b, reason: collision with root package name */
    public j f1253b;

    public b(h hVar) {
        this.f1252a = hVar;
    }

    @Override // G0.i
    public final void b(int i6, float f6, int i7) {
        if (this.f1253b != null) {
            float f7 = -f6;
            int i8 = 0;
            while (true) {
                h hVar = this.f1252a;
                if (i8 < hVar.v()) {
                    View u4 = hVar.u(i8);
                    if (u4 != null) {
                        ((com.luutinhit.launcherios.themestudio.j) this.f1253b).getClass();
                        int i9 = SlidingUpWidgetsAppStyle.f0;
                        ViewPager2 viewPager2 = (ViewPager2) u4.getParent().getParent();
                        float I5 = ((AbstractC2057L.I(u4) - i6) + f7) * (-((r3.f20484k * 2) + r3.f20485l));
                        if (viewPager2.getOrientation() == 0) {
                            WeakHashMap weakHashMap = S.f2213a;
                            if (viewPager2.getLayoutDirection() == 1) {
                                u4.setTranslationX(-I5);
                            } else {
                                u4.setTranslationX(I5);
                            }
                        } else {
                            u4.setTranslationY(I5);
                        }
                        i8++;
                    } else {
                        Locale locale = Locale.US;
                        throw new IllegalStateException("LayoutManager returned a null child at pos " + i8 + "/" + hVar.v() + " while transforming pages");
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override // G0.i
    public final void a(int i6) {
    }

    @Override // G0.i
    public final void c(int i6) {
    }
}
