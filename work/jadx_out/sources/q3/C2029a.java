package q3;

import s0.AbstractC2102d;
import s0.m;

/* renamed from: q3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2029a extends AbstractC2102d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f23486d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2029a(m mVar, int i6) {
        super(mVar);
        this.f23486d = i6;
    }

    @Override // s0.p
    public final String b() {
        switch (this.f23486d) {
            case 0:
                return "DELETE FROM `LeftPageWidget` WHERE `widgetId` = ?";
            default:
                return "UPDATE OR REPLACE `LeftPageWidget` SET `widgetId` = ?,`layoutId` = ?,`order` = ?,`size` = ?,`type` = ? WHERE `widgetId` = ?";
        }
    }
}
