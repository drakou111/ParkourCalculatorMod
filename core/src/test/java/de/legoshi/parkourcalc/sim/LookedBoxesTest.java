package de.legoshi.parkourcalc.sim;

import de.legoshi.parkourcalc.core.save.SaveFile;
import de.legoshi.parkourcalc.core.save.SaveIO;
import de.legoshi.parkourcalc.core.sim.Hitbox;
import de.legoshi.parkourcalc.core.sim.LookedBoxes;
import de.legoshi.parkourcalc.core.sim.StartResumeState;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

public class LookedBoxesTest {

    private static final Hitbox ALONG_X = new Hitbox(0.0, 0.0, 0.125, 1.0, 1.0, 0.875);
    private static final Hitbox ALONG_Z = new Hitbox(0.125, 0.0, 0.0, 0.875, 1.0, 1.0);

    @Test
    public void aNewLookLeavesOlderCheckpointsAlone() {
        LookedBoxes first = LookedBoxes.NONE.with("anvil", ALONG_X);
        LookedBoxes second = first.with("anvil", ALONG_Z);
        assertNull(LookedBoxes.NONE.get("anvil"));
        assertEquals(ALONG_X, first.get("anvil"));
        assertEquals(ALONG_Z, second.get("anvil"));
        assertSame(second, second.with("anvil", ALONG_Z));
    }

    @Test
    public void aSavedStartKeepsTheBoxes() {
        StartResumeState resume = new StartResumeState();
        assertEquals(LookedBoxes.NONE, reload(resume).lookedBoxes);
        assertTrue(resume.sameAs(reload(resume)));

        resume.lookedBoxes = LookedBoxes.NONE.with("anvil", ALONG_X).with("chest", ALONG_Z);
        assertEquals(resume.lookedBoxes, reload(resume).lookedBoxes);
        assertTrue(resume.sameAs(reload(resume)));
        assertTrue(resume.sameAs(resume.copy()));
        assertFalse(resume.sameAs(new StartResumeState()));
    }

    private static StartResumeState reload(StartResumeState resume) {
        SaveFile file = new SaveFile();
        file.start = new SaveFile.Start();
        file.start.resume = SaveIO.toSaveResume(resume);
        return SaveIO.resumeOf(SaveIO.parseSafe(SaveIO.undoJson(file)).start);
    }
}
