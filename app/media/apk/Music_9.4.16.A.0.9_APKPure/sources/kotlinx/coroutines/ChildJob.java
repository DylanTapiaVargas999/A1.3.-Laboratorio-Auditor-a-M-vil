package kotlinx.coroutines;
/* loaded from: classes2.dex */
public interface ChildJob extends Job {
    void parentCancelled(ParentJob parentJob);
}
