package Z0;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import t1.C2123b;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Class f4254a;

    /* renamed from: b, reason: collision with root package name */
    public final List f4255b;

    /* renamed from: c, reason: collision with root package name */
    public final l1.a f4256c;

    /* renamed from: d, reason: collision with root package name */
    public final C2123b f4257d;
    public final String e;

    public j(Class cls, Class cls2, Class cls3, List list, l1.a aVar, C2123b c2123b) {
        this.f4254a = cls;
        this.f4255b = list;
        this.f4256c = aVar;
        this.f4257d = c2123b;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b8, code lost:
    
        if (r0 == 3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bd, code lost:
    
        if (r2 != 2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r0 == 1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c6, code lost:
    
        if (r0 != 5) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c8, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d1, code lost:
    
        if (r0 != 5) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z a(int i6, int i7, E1.h hVar, X0.i iVar, com.bumptech.glide.load.data.g gVar) {
        z zVar;
        X0.m mVar;
        int i8;
        boolean z5;
        boolean z6;
        boolean z7;
        X0.f dVar;
        String str;
        C2123b c2123b = this.f4257d;
        List list = (List) c2123b.a();
        try {
            z b2 = b(gVar, i6, i7, iVar, list);
            c2123b.c(list);
            i iVar2 = (i) hVar.f1071l;
            iVar2.getClass();
            Class<?> cls = b2.get().getClass();
            int i9 = hVar.f1070k;
            g gVar2 = iVar2.f4238k;
            X0.l lVar = null;
            if (i9 != 4) {
                X0.m e = gVar2.e(cls);
                mVar = e;
                zVar = e.b(iVar2.f4245r, b2, iVar2.f4249v, iVar2.f4250w);
            } else {
                zVar = b2;
                mVar = null;
            }
            if (!b2.equals(zVar)) {
                b2.e();
            }
            if (gVar2.f4207c.b().f6798d.b(zVar.d()) != null) {
                com.bumptech.glide.j b6 = gVar2.f4207c.b();
                b6.getClass();
                lVar = b6.f6798d.b(zVar.d());
                if (lVar != null) {
                    i8 = lVar.l(iVar2.f4252y);
                } else {
                    throw new com.bumptech.glide.i(zVar.d());
                }
            } else {
                i8 = 3;
            }
            X0.l lVar2 = lVar;
            X0.f fVar = iVar2.f4227D;
            ArrayList b7 = gVar2.b();
            int size = b7.size();
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    if (((d1.r) b7.get(i10)).f21084a.equals(fVar)) {
                        z5 = true;
                        break;
                    }
                    i10++;
                } else {
                    z5 = false;
                    break;
                }
            }
            switch (iVar2.f4251x.f4262a) {
                case 0:
                    if (i9 != 4) {
                        break;
                    }
                    z6 = false;
                    break;
                case 1:
                case 2:
                    z6 = false;
                    break;
                case 3:
                    if (i9 != 4) {
                        break;
                    }
                    z6 = false;
                    break;
                default:
                    z6 = true;
                    if (!z5) {
                        break;
                    }
                    break;
            }
            if (z6) {
                if (lVar2 != null) {
                    int a6 = u.f.a(i8);
                    if (a6 != 0) {
                        if (a6 == 1) {
                            z7 = true;
                            dVar = new B(gVar2.f4207c.f6782a, iVar2.f4227D, iVar2.f4246s, iVar2.f4249v, iVar2.f4250w, mVar, cls, iVar2.f4252y);
                        } else {
                            if (i8 != 1) {
                                if (i8 != 2) {
                                    if (i8 != 3) {
                                        str = "null";
                                    } else {
                                        str = "NONE";
                                    }
                                } else {
                                    str = "TRANSFORMED";
                                }
                            } else {
                                str = "SOURCE";
                            }
                            throw new IllegalArgumentException("Unknown strategy: ".concat(str));
                        }
                    } else {
                        z7 = true;
                        dVar = new d(iVar2.f4227D, iVar2.f4246s);
                    }
                    y yVar = (y) y.f4326o.a();
                    yVar.f4330n = false;
                    yVar.f4329m = z7;
                    yVar.f4328l = zVar;
                    g2.e eVar = iVar2.f4243p;
                    eVar.f21497l = dVar;
                    eVar.f21498m = lVar2;
                    eVar.f21499n = yVar;
                    zVar = yVar;
                } else {
                    throw new com.bumptech.glide.i(zVar.get().getClass());
                }
            }
            return this.f4256c.e(zVar, iVar);
        } catch (Throwable th) {
            c2123b.c(list);
            throw th;
        }
    }

    public final z b(com.bumptech.glide.load.data.g gVar, int i6, int i7, X0.i iVar, List list) {
        List list2 = this.f4255b;
        int size = list2.size();
        z zVar = null;
        for (int i8 = 0; i8 < size; i8++) {
            X0.k kVar = (X0.k) list2.get(i8);
            try {
                if (kVar.b(gVar.a(), iVar)) {
                    zVar = kVar.a(gVar.a(), i6, i7, iVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(kVar);
                }
                list.add(e);
            }
            if (zVar != null) {
                break;
            }
        }
        if (zVar != null) {
            return zVar;
        }
        throw new u(this.e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f4254a + ", decoders=" + this.f4255b + ", transcoder=" + this.f4256c + '}';
    }
}
