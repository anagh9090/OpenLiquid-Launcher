package X2;

import D1.m;
import e3.C1732a;
import e3.C1733b;

/* loaded from: classes.dex */
public final class a extends j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4046a;

    public /* synthetic */ a(int i6) {
        this.f4046a = i6;
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        switch (this.f4046a) {
            case 0:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                return Double.valueOf(c1732a.E());
            default:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                return Float.valueOf((float) c1732a.E());
        }
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        switch (this.f4046a) {
            case 0:
                Number number = (Number) obj;
                if (number == null) {
                    c1733b.A();
                    return;
                }
                double doubleValue = number.doubleValue();
                m.c(doubleValue);
                c1733b.D(doubleValue);
                return;
            default:
                Number number2 = (Number) obj;
                if (number2 == null) {
                    c1733b.A();
                    return;
                }
                float floatValue = number2.floatValue();
                m.c(floatValue);
                if (!(number2 instanceof Float)) {
                    number2 = Float.valueOf(floatValue);
                }
                c1733b.F(number2);
                return;
        }
    }
}
