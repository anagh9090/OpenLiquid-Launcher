package G0;

import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;

/* loaded from: classes.dex */
public final class f extends i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1269a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1270b;

    public /* synthetic */ f(ViewPager2 viewPager2, int i6) {
        this.f1269a = i6;
        this.f1270b = viewPager2;
    }

    @Override // G0.i
    public void a(int i6) {
        switch (this.f1269a) {
            case 0:
                if (i6 == 0) {
                    ((ViewPager2) this.f1270b).c();
                    return;
                }
                return;
            case 1:
            default:
                return;
            case 2:
                try {
                    ArrayList arrayList = (ArrayList) this.f1270b;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ((i) obj).a(i6);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
        }
    }

    @Override // G0.i
    public void b(int i6, float f6, int i7) {
        switch (this.f1269a) {
            case 2:
                try {
                    ArrayList arrayList = (ArrayList) this.f1270b;
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList.get(i8);
                        i8++;
                        ((i) obj).b(i6, f6, i7);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
            default:
                return;
        }
    }

    @Override // G0.i
    public final void c(int i6) {
        switch (this.f1269a) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.f1270b;
                if (viewPager2.f6564m != i6) {
                    viewPager2.f6564m = i6;
                    viewPager2.f6561C.r();
                    return;
                }
                return;
            case 1:
                ViewPager2 viewPager22 = (ViewPager2) this.f1270b;
                viewPager22.clearFocus();
                if (viewPager22.hasFocus()) {
                    viewPager22.f6570s.requestFocus(2);
                    return;
                }
                return;
            default:
                try {
                    ArrayList arrayList = (ArrayList) this.f1270b;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ((i) obj).c(i6);
                    }
                    return;
                } catch (ConcurrentModificationException e) {
                    throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e);
                }
        }
    }

    public f() {
        this.f1269a = 2;
        this.f1270b = new ArrayList(3);
    }
}
