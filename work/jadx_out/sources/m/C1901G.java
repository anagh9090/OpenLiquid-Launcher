package m;

import l.InterfaceC1871A;

/* renamed from: m.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1901G extends AbstractViewOnTouchListenerC1915g0 {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ J f22381t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ M f22382u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1901G(M m5, M m6, J j6) {
        super(m6);
        this.f22382u = m5;
        this.f22381t = j6;
    }

    @Override // m.AbstractViewOnTouchListenerC1915g0
    public final InterfaceC1871A b() {
        return this.f22381t;
    }

    @Override // m.AbstractViewOnTouchListenerC1915g0
    public final boolean e() {
        M m5 = this.f22382u;
        if (!m5.getInternalPopup().a()) {
            m5.f22407p.l(m5.getTextDirection(), m5.getTextAlignment());
            return true;
        }
        return true;
    }
}
