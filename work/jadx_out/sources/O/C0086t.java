package O;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* renamed from: O.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0086t implements InterfaceC0087u {

    /* renamed from: k, reason: collision with root package name */
    public final ScrollFeedbackProvider f2290k;

    public C0086t(NestedScrollView nestedScrollView) {
        this.f2290k = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // O.InterfaceC0087u
    public final void a(int i6, int i7, int i8, boolean z5) {
        this.f2290k.onScrollLimit(i6, i7, i8, z5);
    }

    @Override // O.InterfaceC0087u
    public final void h(int i6, int i7, int i8, int i9) {
        this.f2290k.onScrollProgress(i6, i7, i8, i9);
    }
}
