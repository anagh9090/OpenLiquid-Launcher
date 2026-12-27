package a3;

import P4.C0104l;
import b3.AbstractC0221a;
import e3.C1732a;
import e3.C1733b;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import k0.AbstractC1854a;

/* renamed from: a3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0166d extends X2.j {

    /* renamed from: b, reason: collision with root package name */
    public static final C0163a f4617b = new C0163a(1);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4618a;

    public C0166d() {
        ArrayList arrayList = new ArrayList();
        this.f4618a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (Z2.h.f4350a >= 9) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        if (c1732a.N() == 9) {
            c1732a.J();
            return null;
        }
        String L5 = c1732a.L();
        synchronized (this.f4618a) {
            try {
                ArrayList arrayList = this.f4618a;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    try {
                        return ((DateFormat) obj).parse(L5);
                    } catch (ParseException unused) {
                    }
                }
                try {
                    return AbstractC0221a.b(L5, new ParsePosition(0));
                } catch (ParseException e) {
                    StringBuilder p5 = AbstractC1854a.p("Failed parsing '", L5, "' as Date; at path ");
                    p5.append(c1732a.z(true));
                    throw new C0104l(2, p5.toString(), e);
                }
            } finally {
            }
        }
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            c1733b.A();
            return;
        }
        DateFormat dateFormat = (DateFormat) this.f4618a.get(0);
        synchronized (this.f4618a) {
            format = dateFormat.format(date);
        }
        c1733b.G(format);
    }
}
