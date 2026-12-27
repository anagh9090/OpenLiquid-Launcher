package Z0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import t1.C2123b;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final C2123b f4323a;

    /* renamed from: b, reason: collision with root package name */
    public final List f4324b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4325c;

    public x(Class cls, Class cls2, Class cls3, List list, C2123b c2123b) {
        this.f4323a = c2123b;
        if (!list.isEmpty()) {
            this.f4324b = list;
            this.f4325c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
            return;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }

    public final z a(int i6, int i7, E1.h hVar, X0.i iVar, com.bumptech.glide.load.data.g gVar) {
        C2123b c2123b = this.f4323a;
        List list = (List) c2123b.a();
        try {
            List list2 = this.f4324b;
            int size = list2.size();
            z zVar = null;
            for (int i8 = 0; i8 < size; i8++) {
                try {
                    zVar = ((j) list2.get(i8)).a(i6, i7, hVar, iVar, gVar);
                } catch (u e) {
                    list.add(e);
                }
                if (zVar != null) {
                    break;
                }
            }
            if (zVar != null) {
                return zVar;
            }
            throw new u(this.f4325c, new ArrayList(list));
        } finally {
            c2123b.c(list);
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f4324b.toArray()) + '}';
    }
}
