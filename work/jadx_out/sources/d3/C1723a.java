package d3;

import P4.C0104l;
import X2.j;
import a3.C0163a;
import e3.C1732a;
import e3.C1733b;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import k0.AbstractC1854a;

/* renamed from: d3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1723a extends j {

    /* renamed from: c, reason: collision with root package name */
    public static final C0163a f21107c = new C0163a(4);

    /* renamed from: d, reason: collision with root package name */
    public static final C0163a f21108d = new C0163a(5);
    public static final C0163a e = new C0163a(6);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21109a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f21110b;

    public C1723a(int i6) {
        this.f21109a = i6;
        switch (i6) {
            case 1:
                this.f21110b = new SimpleDateFormat("hh:mm:ss a");
                return;
            default:
                this.f21110b = new SimpleDateFormat("MMM d, yyyy");
                return;
        }
    }

    private final Object c(C1732a c1732a) {
        Time time;
        if (c1732a.N() == 9) {
            c1732a.J();
            return null;
        }
        String L5 = c1732a.L();
        try {
            synchronized (this) {
                time = new Time(((SimpleDateFormat) this.f21110b).parse(L5).getTime());
            }
            return time;
        } catch (ParseException e4) {
            StringBuilder p5 = AbstractC1854a.p("Failed parsing '", L5, "' as SQL Time; at path ");
            p5.append(c1732a.z(true));
            throw new C0104l(2, p5.toString(), e4);
        }
    }

    private final void d(C1733b c1733b, Object obj) {
        String format;
        Time time = (Time) obj;
        if (time == null) {
            c1733b.A();
            return;
        }
        synchronized (this) {
            format = ((SimpleDateFormat) this.f21110b).format((Date) time);
        }
        c1733b.G(format);
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        Date parse;
        switch (this.f21109a) {
            case 0:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                String L5 = c1732a.L();
                try {
                    synchronized (this) {
                        parse = ((SimpleDateFormat) this.f21110b).parse(L5);
                    }
                    return new java.sql.Date(parse.getTime());
                } catch (ParseException e4) {
                    StringBuilder p5 = AbstractC1854a.p("Failed parsing '", L5, "' as SQL Date; at path ");
                    p5.append(c1732a.z(true));
                    throw new C0104l(2, p5.toString(), e4);
                }
            case 1:
                return c(c1732a);
            default:
                Date date = (Date) ((j) this.f21110b).a(c1732a);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
        }
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        String format;
        switch (this.f21109a) {
            case 0:
                java.sql.Date date = (java.sql.Date) obj;
                if (date == null) {
                    c1733b.A();
                    return;
                }
                synchronized (this) {
                    format = ((SimpleDateFormat) this.f21110b).format((Date) date);
                }
                c1733b.G(format);
                return;
            case 1:
                d(c1733b, obj);
                return;
            default:
                ((j) this.f21110b).b(c1733b, (Timestamp) obj);
                return;
        }
    }

    public C1723a(j jVar) {
        this.f21109a = 2;
        this.f21110b = jVar;
    }
}
