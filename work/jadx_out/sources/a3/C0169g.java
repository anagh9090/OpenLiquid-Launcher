package a3;

import P4.C0104l;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.Up;
import e3.C1732a;
import e3.C1733b;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import k0.AbstractC1854a;

/* renamed from: a3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0169g extends X2.j {

    /* renamed from: b, reason: collision with root package name */
    public static final C0168f f4625b = new C0168f(new C0169g(0), 0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4626a;

    public /* synthetic */ C0169g(int i6) {
        this.f4626a = i6;
    }

    public static X2.e c(C1732a c1732a, int i6) {
        int a6 = u.f.a(i6);
        if (a6 != 5) {
            if (a6 != 6) {
                if (a6 != 7) {
                    if (a6 == 8) {
                        c1732a.J();
                        return X2.g.f4051k;
                    }
                    throw new IllegalStateException("Unexpected token: ".concat(Up.v(i6)));
                }
                return new X2.i(Boolean.valueOf(c1732a.D()));
            }
            return new X2.i(new Z2.i(c1732a.L()));
        }
        return new X2.i(c1732a.L());
    }

    public static void d(C1733b c1733b, X2.e eVar) {
        boolean parseBoolean;
        if (eVar != null && !(eVar instanceof X2.g)) {
            boolean z5 = eVar instanceof X2.i;
            if (z5) {
                if (z5) {
                    X2.i iVar = (X2.i) eVar;
                    Serializable serializable = iVar.f4053k;
                    if (serializable instanceof Number) {
                        c1733b.F(iVar.c());
                        return;
                    }
                    if (serializable instanceof Boolean) {
                        if (serializable instanceof Boolean) {
                            parseBoolean = ((Boolean) serializable).booleanValue();
                        } else {
                            parseBoolean = Boolean.parseBoolean(iVar.d());
                        }
                        c1733b.H(parseBoolean);
                        return;
                    }
                    c1733b.G(iVar.d());
                    return;
                }
                throw new IllegalStateException("Not a JSON Primitive: " + eVar);
            }
            boolean z6 = eVar instanceof X2.d;
            if (z6) {
                c1733b.c();
                if (z6) {
                    ArrayList arrayList = ((X2.d) eVar).f4050k;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        d(c1733b, (X2.e) obj);
                    }
                    c1733b.l();
                    return;
                }
                throw new IllegalStateException("Not a JSON Array: " + eVar);
            }
            boolean z7 = eVar instanceof X2.h;
            if (z7) {
                c1733b.g();
                if (z7) {
                    Iterator it = ((Z2.k) ((X2.h) eVar).f4052k.entrySet()).iterator();
                    while (((Z2.j) it).hasNext()) {
                        Z2.l b2 = ((Z2.j) it).b();
                        c1733b.y((String) b2.getKey());
                        d(c1733b, (X2.e) b2.getValue());
                    }
                    c1733b.p();
                    return;
                }
                throw new IllegalStateException("Not a JSON Object: " + eVar);
            }
            throw new IllegalArgumentException("Couldn't write " + eVar.getClass());
        }
        c1733b.A();
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        String str;
        String str2;
        X2.e dVar;
        String str3;
        X2.e dVar2;
        boolean z5;
        boolean z6;
        switch (this.f4626a) {
            case 0:
                int N5 = c1732a.N();
                int a6 = u.f.a(N5);
                if (a6 != 5 && a6 != 6) {
                    if (a6 == 8) {
                        c1732a.J();
                        return null;
                    }
                    throw new C0104l("Expecting number, got: " + Up.v(N5) + "; at path " + c1732a.z(false), 2);
                }
                return new Z2.i(c1732a.L());
            case 1:
                ArrayList arrayList = new ArrayList();
                c1732a.a();
                while (c1732a.A()) {
                    try {
                        arrayList.add(Integer.valueOf(c1732a.F()));
                    } catch (NumberFormatException e) {
                        throw new C0104l(2, e);
                    }
                }
                c1732a.l();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i6 = 0; i6 < size; i6++) {
                    atomicIntegerArray.set(i6, ((Integer) arrayList.get(i6)).intValue());
                }
                return atomicIntegerArray;
            case 2:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                try {
                    return Long.valueOf(c1732a.G());
                } catch (NumberFormatException e4) {
                    throw new C0104l(2, e4);
                }
            case 3:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                return Float.valueOf((float) c1732a.E());
            case 4:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                return Double.valueOf(c1732a.E());
            case 5:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                String L5 = c1732a.L();
                if (L5.length() == 1) {
                    return Character.valueOf(L5.charAt(0));
                }
                StringBuilder p5 = AbstractC1854a.p("Expecting character, got: ", L5, "; at ");
                p5.append(c1732a.z(true));
                throw new C0104l(p5.toString(), 2);
            case 6:
                int N6 = c1732a.N();
                if (N6 == 9) {
                    c1732a.J();
                    return null;
                }
                if (N6 == 8) {
                    return Boolean.toString(c1732a.D());
                }
                return c1732a.L();
            case 7:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                String L6 = c1732a.L();
                try {
                    return new BigDecimal(L6);
                } catch (NumberFormatException e6) {
                    StringBuilder p6 = AbstractC1854a.p("Failed parsing '", L6, "' as BigDecimal; at path ");
                    p6.append(c1732a.z(true));
                    throw new C0104l(2, p6.toString(), e6);
                }
            case 8:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                String L7 = c1732a.L();
                try {
                    return new BigInteger(L7);
                } catch (NumberFormatException e7) {
                    StringBuilder p7 = AbstractC1854a.p("Failed parsing '", L7, "' as BigInteger; at path ");
                    p7.append(c1732a.z(true));
                    throw new C0104l(2, p7.toString(), e7);
                }
            case 9:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                return new Z2.i(c1732a.L());
            case 10:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                return new StringBuilder(c1732a.L());
            case 11:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case 12:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                return new StringBuffer(c1732a.L());
            case 13:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                String L8 = c1732a.L();
                if ("null".equals(L8)) {
                    return null;
                }
                return new URL(L8);
            case 14:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                try {
                    String L9 = c1732a.L();
                    if ("null".equals(L9)) {
                        return null;
                    }
                    return new URI(L9);
                } catch (URISyntaxException e8) {
                    throw new C0104l(2, e8);
                }
            case 15:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                return InetAddress.getByName(c1732a.L());
            case 16:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                String L10 = c1732a.L();
                try {
                    return UUID.fromString(L10);
                } catch (IllegalArgumentException e9) {
                    StringBuilder p8 = AbstractC1854a.p("Failed parsing '", L10, "' as UUID; at path ");
                    p8.append(c1732a.z(true));
                    throw new C0104l(2, p8.toString(), e9);
                }
            case 17:
                String L11 = c1732a.L();
                try {
                    return Currency.getInstance(L11);
                } catch (IllegalArgumentException e10) {
                    StringBuilder p9 = AbstractC1854a.p("Failed parsing '", L11, "' as Currency; at path ");
                    p9.append(c1732a.z(true));
                    throw new C0104l(2, p9.toString(), e10);
                }
            case 18:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                c1732a.c();
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (c1732a.N() != 4) {
                    String H5 = c1732a.H();
                    int F4 = c1732a.F();
                    if ("year".equals(H5)) {
                        i7 = F4;
                    } else if ("month".equals(H5)) {
                        i8 = F4;
                    } else if ("dayOfMonth".equals(H5)) {
                        i9 = F4;
                    } else if ("hourOfDay".equals(H5)) {
                        i10 = F4;
                    } else if ("minute".equals(H5)) {
                        i11 = F4;
                    } else if ("second".equals(H5)) {
                        i12 = F4;
                    }
                }
                c1732a.p();
                return new GregorianCalendar(i7, i8, i9, i10, i11, i12);
            case 19:
                String str4 = null;
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(c1732a.L(), "_");
                if (stringTokenizer.hasMoreElements()) {
                    str = stringTokenizer.nextToken();
                } else {
                    str = null;
                }
                if (stringTokenizer.hasMoreElements()) {
                    str2 = stringTokenizer.nextToken();
                } else {
                    str2 = null;
                }
                if (stringTokenizer.hasMoreElements()) {
                    str4 = stringTokenizer.nextToken();
                }
                if (str2 == null && str4 == null) {
                    return new Locale(str);
                }
                if (str4 == null) {
                    return new Locale(str, str2);
                }
                return new Locale(str, str2, str4);
            case 20:
                int N7 = c1732a.N();
                int a7 = u.f.a(N7);
                if (a7 != 0) {
                    if (a7 != 2) {
                        dVar = null;
                    } else {
                        c1732a.c();
                        dVar = new X2.h();
                    }
                } else {
                    c1732a.a();
                    dVar = new X2.d();
                }
                if (dVar == null) {
                    return c(c1732a, N7);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (c1732a.A()) {
                        if (dVar instanceof X2.h) {
                            str3 = c1732a.H();
                        } else {
                            str3 = null;
                        }
                        int N8 = c1732a.N();
                        int a8 = u.f.a(N8);
                        if (a8 != 0) {
                            if (a8 != 2) {
                                dVar2 = null;
                            } else {
                                c1732a.c();
                                dVar2 = new X2.h();
                            }
                        } else {
                            c1732a.a();
                            dVar2 = new X2.d();
                        }
                        if (dVar2 != null) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (dVar2 == null) {
                            dVar2 = c(c1732a, N8);
                        }
                        if (dVar instanceof X2.d) {
                            ((X2.d) dVar).f4050k.add(dVar2);
                        } else {
                            ((X2.h) dVar).f4052k.put(str3, dVar2);
                        }
                        if (z5) {
                            arrayDeque.addLast(dVar);
                            dVar = dVar2;
                        }
                    } else {
                        if (dVar instanceof X2.d) {
                            c1732a.l();
                        } else {
                            c1732a.p();
                        }
                        if (arrayDeque.isEmpty()) {
                            return dVar;
                        }
                        dVar = (X2.e) arrayDeque.removeLast();
                    }
                }
            case C0898l7.zzm /* 21 */:
                BitSet bitSet = new BitSet();
                c1732a.a();
                int N9 = c1732a.N();
                int i13 = 0;
                while (N9 != 2) {
                    int a9 = u.f.a(N9);
                    if (a9 != 5 && a9 != 6) {
                        if (a9 == 7) {
                            z6 = c1732a.D();
                        } else {
                            throw new C0104l("Invalid bitset value type: " + Up.v(N9) + "; at path " + c1732a.z(false), 2);
                        }
                    } else {
                        int F5 = c1732a.F();
                        if (F5 == 0) {
                            z6 = false;
                        } else if (F5 == 1) {
                            z6 = true;
                        } else {
                            throw new C0104l("Invalid bitset value " + F5 + ", expected 0 or 1; at path " + c1732a.z(true), 2);
                        }
                    }
                    if (z6) {
                        bitSet.set(i13);
                    }
                    i13++;
                    N9 = c1732a.N();
                }
                c1732a.l();
                return bitSet;
            case 22:
                int N10 = c1732a.N();
                if (N10 == 9) {
                    c1732a.J();
                    return null;
                }
                if (N10 == 6) {
                    return Boolean.valueOf(Boolean.parseBoolean(c1732a.L()));
                }
                return Boolean.valueOf(c1732a.D());
            case 23:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                return Boolean.valueOf(c1732a.L());
            case 24:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                try {
                    int F6 = c1732a.F();
                    if (F6 <= 255 && F6 >= -128) {
                        return Byte.valueOf((byte) F6);
                    }
                    throw new C0104l("Lossy conversion from " + F6 + " to byte; at path " + c1732a.z(true), 2);
                } catch (NumberFormatException e11) {
                    throw new C0104l(2, e11);
                }
            case 25:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                try {
                    int F7 = c1732a.F();
                    if (F7 <= 65535 && F7 >= -32768) {
                        return Short.valueOf((short) F7);
                    }
                    throw new C0104l("Lossy conversion from " + F7 + " to short; at path " + c1732a.z(true), 2);
                } catch (NumberFormatException e12) {
                    throw new C0104l(2, e12);
                }
            case 26:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                try {
                    return Integer.valueOf(c1732a.F());
                } catch (NumberFormatException e13) {
                    throw new C0104l(2, e13);
                }
            case 27:
                try {
                    return new AtomicInteger(c1732a.F());
                } catch (NumberFormatException e14) {
                    throw new C0104l(2, e14);
                }
            default:
                return new AtomicBoolean(c1732a.D());
        }
    }

    @Override // X2.j
    public final void b(C1733b c1733b, Object obj) {
        String valueOf;
        String sb;
        String stringBuffer;
        String externalForm;
        String aSCIIString;
        String hostAddress;
        String uuid;
        String locale;
        String str;
        String bool;
        switch (this.f4626a) {
            case 0:
                c1733b.F((Number) obj);
                return;
            case 1:
                c1733b.c();
                int length = ((AtomicIntegerArray) obj).length();
                for (int i6 = 0; i6 < length; i6++) {
                    c1733b.E(r6.get(i6));
                }
                c1733b.l();
                return;
            case 2:
                Number number = (Number) obj;
                if (number == null) {
                    c1733b.A();
                    return;
                } else {
                    c1733b.E(number.longValue());
                    return;
                }
            case 3:
                Number number2 = (Number) obj;
                if (number2 == null) {
                    c1733b.A();
                    return;
                }
                if (!(number2 instanceof Float)) {
                    number2 = Float.valueOf(number2.floatValue());
                }
                c1733b.F(number2);
                return;
            case 4:
                Number number3 = (Number) obj;
                if (number3 == null) {
                    c1733b.A();
                    return;
                } else {
                    c1733b.D(number3.doubleValue());
                    return;
                }
            case 5:
                Character ch = (Character) obj;
                if (ch == null) {
                    valueOf = null;
                } else {
                    valueOf = String.valueOf(ch);
                }
                c1733b.G(valueOf);
                return;
            case 6:
                c1733b.G((String) obj);
                return;
            case 7:
                c1733b.F((BigDecimal) obj);
                return;
            case 8:
                c1733b.F((BigInteger) obj);
                return;
            case 9:
                c1733b.F((Z2.i) obj);
                return;
            case 10:
                StringBuilder sb2 = (StringBuilder) obj;
                if (sb2 == null) {
                    sb = null;
                } else {
                    sb = sb2.toString();
                }
                c1733b.G(sb);
                return;
            case 11:
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            case 12:
                StringBuffer stringBuffer2 = (StringBuffer) obj;
                if (stringBuffer2 == null) {
                    stringBuffer = null;
                } else {
                    stringBuffer = stringBuffer2.toString();
                }
                c1733b.G(stringBuffer);
                return;
            case 13:
                URL url = (URL) obj;
                if (url == null) {
                    externalForm = null;
                } else {
                    externalForm = url.toExternalForm();
                }
                c1733b.G(externalForm);
                return;
            case 14:
                URI uri = (URI) obj;
                if (uri == null) {
                    aSCIIString = null;
                } else {
                    aSCIIString = uri.toASCIIString();
                }
                c1733b.G(aSCIIString);
                return;
            case 15:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress == null) {
                    hostAddress = null;
                } else {
                    hostAddress = inetAddress.getHostAddress();
                }
                c1733b.G(hostAddress);
                return;
            case 16:
                UUID uuid2 = (UUID) obj;
                if (uuid2 == null) {
                    uuid = null;
                } else {
                    uuid = uuid2.toString();
                }
                c1733b.G(uuid);
                return;
            case 17:
                c1733b.G(((Currency) obj).getCurrencyCode());
                return;
            case 18:
                if (((Calendar) obj) == null) {
                    c1733b.A();
                    return;
                }
                c1733b.g();
                c1733b.y("year");
                c1733b.E(r6.get(1));
                c1733b.y("month");
                c1733b.E(r6.get(2));
                c1733b.y("dayOfMonth");
                c1733b.E(r6.get(5));
                c1733b.y("hourOfDay");
                c1733b.E(r6.get(11));
                c1733b.y("minute");
                c1733b.E(r6.get(12));
                c1733b.y("second");
                c1733b.E(r6.get(13));
                c1733b.p();
                return;
            case 19:
                Locale locale2 = (Locale) obj;
                if (locale2 == null) {
                    locale = null;
                } else {
                    locale = locale2.toString();
                }
                c1733b.G(locale);
                return;
            case 20:
                d(c1733b, (X2.e) obj);
                return;
            case C0898l7.zzm /* 21 */:
                BitSet bitSet = (BitSet) obj;
                c1733b.c();
                int length2 = bitSet.length();
                for (int i7 = 0; i7 < length2; i7++) {
                    c1733b.E(bitSet.get(i7) ? 1L : 0L);
                }
                c1733b.l();
                return;
            case 22:
                Boolean bool2 = (Boolean) obj;
                if (bool2 == null) {
                    c1733b.A();
                    return;
                }
                c1733b.I();
                c1733b.a();
                if (bool2.booleanValue()) {
                    str = "true";
                } else {
                    str = "false";
                }
                c1733b.f21316k.write(str);
                return;
            case 23:
                Boolean bool3 = (Boolean) obj;
                if (bool3 == null) {
                    bool = "null";
                } else {
                    bool = bool3.toString();
                }
                c1733b.G(bool);
                return;
            case 24:
                if (((Number) obj) == null) {
                    c1733b.A();
                    return;
                } else {
                    c1733b.E(r6.byteValue());
                    return;
                }
            case 25:
                if (((Number) obj) == null) {
                    c1733b.A();
                    return;
                } else {
                    c1733b.E(r6.shortValue());
                    return;
                }
            case 26:
                if (((Number) obj) == null) {
                    c1733b.A();
                    return;
                } else {
                    c1733b.E(r6.intValue());
                    return;
                }
            case 27:
                c1733b.E(((AtomicInteger) obj).get());
                return;
            default:
                c1733b.H(((AtomicBoolean) obj).get());
                return;
        }
    }
}
