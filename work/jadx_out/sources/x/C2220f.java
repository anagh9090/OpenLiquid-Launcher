package x;

import java.util.ArrayList;

/* renamed from: x.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2220f implements InterfaceC2218d {

    /* renamed from: d, reason: collision with root package name */
    public final o f24967d;

    /* renamed from: f, reason: collision with root package name */
    public int f24968f;
    public int g;

    /* renamed from: a, reason: collision with root package name */
    public o f24964a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f24965b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f24966c = false;
    public int e = 1;

    /* renamed from: h, reason: collision with root package name */
    public int f24969h = 1;

    /* renamed from: i, reason: collision with root package name */
    public g f24970i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f24971j = false;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f24972k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f24973l = new ArrayList();

    public C2220f(o oVar) {
        this.f24967d = oVar;
    }

    @Override // x.InterfaceC2218d
    public final void a(InterfaceC2218d interfaceC2218d) {
        ArrayList arrayList = this.f24973l;
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            if (!((C2220f) obj).f24971j) {
                return;
            }
        }
        this.f24966c = true;
        o oVar = this.f24964a;
        if (oVar != null) {
            oVar.a(this);
        }
        if (this.f24965b) {
            this.f24967d.a(this);
            return;
        }
        int size2 = arrayList.size();
        C2220f c2220f = null;
        int i8 = 0;
        while (i8 < size2) {
            Object obj2 = arrayList.get(i8);
            i8++;
            C2220f c2220f2 = (C2220f) obj2;
            if (!(c2220f2 instanceof g)) {
                i6++;
                c2220f = c2220f2;
            }
        }
        if (c2220f != null && i6 == 1 && c2220f.f24971j) {
            g gVar = this.f24970i;
            if (gVar != null) {
                if (gVar.f24971j) {
                    this.f24968f = this.f24969h * gVar.g;
                } else {
                    return;
                }
            }
            d(c2220f.g + this.f24968f);
        }
        o oVar2 = this.f24964a;
        if (oVar2 != null) {
            oVar2.a(this);
        }
    }

    public final void b(o oVar) {
        this.f24972k.add(oVar);
        if (this.f24971j) {
            oVar.a(oVar);
        }
    }

    public final void c() {
        this.f24973l.clear();
        this.f24972k.clear();
        this.f24971j = false;
        this.g = 0;
        this.f24966c = false;
        this.f24965b = false;
    }

    public void d(int i6) {
        if (!this.f24971j) {
            this.f24971j = true;
            this.g = i6;
            ArrayList arrayList = this.f24972k;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                InterfaceC2218d interfaceC2218d = (InterfaceC2218d) obj;
                interfaceC2218d.a(interfaceC2218d);
            }
        }
    }

    public final String toString() {
        String str;
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f24967d.f24987b.f24474j0);
        sb.append(":");
        switch (this.e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        if (this.f24971j) {
            obj = Integer.valueOf(this.g);
        } else {
            obj = "unresolved";
        }
        sb.append(obj);
        sb.append(") <t=");
        sb.append(this.f24973l.size());
        sb.append(":d=");
        sb.append(this.f24972k.size());
        sb.append(">");
        return sb.toString();
    }
}
