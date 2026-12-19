package com.josebieco.dirtcheapgolems.gametest;

import com.josebieco.dirtcheapgolems.DirtCheapGolems;
import com.josebieco.dirtcheapgolems.platform.Services;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.gametest.framework.TestData;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Rotation;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Consumer;

/**
 * Registers every {@code @GameTest} of this mod as a vanilla test function.
 * The matching test instances (data/dirtcheapgolems/test_instance/*.json) are produced by datagen,
 * see {@code GameTestInstanceProvider} in the forge module. See README.md in this package.
 */
public final class ModGameTests {
    /** Every class holding {@code @GameTest} methods. Add new test classes here. */
    public static final List<Class<?>> TEST_CLASSES = List.of(
        SmokeTests.class,
        CoreGolemTests.class,
        ActivationTests.class,
        CommandTests.class,
        DirtGolemTests.class,
        SandGolemTests.class,
        NetherrackGolemTests.class,
        EndStoneGolemTests.class,
        GravelGolemTests.class,
        BasaltGolemTests.class,
        MossGolemTests.class,
        CobblestoneGolemTests.class,
        IceGolemTests.class,
        SoulSandGolemTests.class
    );

    private ModGameTests() {}

    public record TestReference(Consumer<GameTestHelper> consumer, TestData<Identifier> data) {}

    /** All tests of the mod, sorted by id. Same ids and data as Forge's {@code ForgeGameTestHooks.gatherTests} gave. */
    public static Map<Identifier, TestReference> gather() {
        var tests = new TreeMap<Identifier, TestReference>();
        for (var cls : TEST_CLASSES) {
            var prefix = cls.getAnnotation(GameTestPrefix.class);
            if (prefix == null) throw new IllegalStateException(cls.getName() + " has no @GameTestPrefix");
            for (Method method : cls.getDeclaredMethods()) {
                var test = method.getAnnotation(GameTest.class);
                if (test == null) continue;
                String owner = cls.getName() + "." + method.getName();
                if (!Modifier.isStatic(method.getModifiers()) || !Modifier.isPublic(method.getModifiers())
                    || method.getParameterCount() != 1 || method.getParameterTypes()[0] != GameTestHelper.class)
                    throw new IllegalStateException("Invalid @GameTest " + owner + ": must be public static void (GameTestHelper)");
                var id = DirtCheapGolems.id(prefix.value() + "/" + snake(method.getName()));
                var data = new TestData<>(
                    test.environment().equals("default") ? Identifier.withDefaultNamespace("default") : key(test.environment()),
                    Level.OVERWORLD,
                    key(test.structure()),
                    test.maxTicks(), 0, true, Rotation.NONE, false, 1, 1, test.skyAccess(), 0);
                if (tests.put(id, new TestReference(invoker(method, owner), data)) != null)
                    throw new IllegalStateException("Duplicate game test id " + id);
            }
        }
        return tests;
    }

    /** Registers every test as a vanilla test function; called on every loader when the gametests property is set. */
    public static void register() {
        gather().forEach((id, ref) -> Services.PLATFORM.register(BuiltInRegistries.TEST_FUNCTION, id.getPath(), ref::consumer));
    }

    private static Consumer<GameTestHelper> invoker(Method method, String owner) {
        return helper -> {
            try {
                method.invoke(null, helper);
            } catch (InvocationTargetException e) {
                if (e.getCause() instanceof RuntimeException runtime) throw runtime;   // assertion failures
                if (e.getCause() instanceof Error error) throw error;
                throw new RuntimeException("Game test " + owner + " threw", e.getCause());
            } catch (IllegalAccessException e) {
                throw new IllegalStateException(e);
            }
        };
    }

    private static Identifier key(String id) {
        return id.indexOf(':') >= 0 ? Identifier.parse(id) : DirtCheapGolems.id(id);
    }

    /** {@code someTestName -> some_test_name}, as Forge named them. */
    static String snake(String name) {
        var out = new StringBuilder();
        for (char c : name.toCharArray()) {
            if (Character.isUpperCase(c)) {
                if (!out.isEmpty()) out.append('_');
                out.append(Character.toLowerCase(c));
            } else out.append(c);
        }
        return out.toString();
    }
}
