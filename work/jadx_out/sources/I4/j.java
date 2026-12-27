package I4;

import H4.l;
import H4.p;

/* loaded from: classes.dex */
public abstract class j {
    public static void a(p pVar) {
        int i6;
        if (pVar instanceof c) {
            i6 = ((c) pVar).b();
        } else if (pVar instanceof H4.a) {
            i6 = 0;
        } else if (pVar instanceof l) {
            i6 = 1;
        } else {
            i6 = 2;
        }
        if (i6 == 2) {
            return;
        }
        ClassCastException classCastException = new ClassCastException(pVar.getClass().getName().concat(" cannot be cast to kotlin.jvm.functions.Function2"));
        d.h(classCastException, j.class.getName());
        throw classCastException;
    }
}
