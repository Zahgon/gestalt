package org.github.gestalt.config.processor.config.transform;

import org.github.gestalt.config.entity.ValidationError;
import org.github.gestalt.config.utils.GResultOf;
import java.util.Base64;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Transformer that when provided an expression in the format int, int(10) or int(10, 10) will replace the value with a random value.
 * For most numeric types it uses Random and the parameters are the origin and bound. For Bytes the parameter is how many bytes to generate.
 *
 * @author <a href="mailto:colin.redmond@outlook.com"> Colin Redmond </a> (c) 2025.
 */
public final class RandomTransformer implements Transformer {

    private static final Pattern randomPattern = Pattern.compile("^(?<type>[A-Za-z]+)(\\((?<p1>[+-]?(\\d+([.]\\d*)?|[.]\\d+)),?(?<p2>[+-]?(\\d+([.]\\d*)?|[.]\\d+))?\\))?$");

    private final Random random;

    /**
     * Create a new RandomTransformer with a random seed.
     */
    public RandomTransformer() {
        random = new Random();
    }

    /**
     * For creating a random transformer with a seed. Mainly used for testing.
     *
     * @param seed the seed for the random variable.
     */
    public RandomTransformer(long seed) {
        random = new Random(seed);
    }

    private String randomChar() {
        return String.valueOf((char) (random.nextInt(26) + 'a'));
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GResultOf<String> process(String path, String key, String rawValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
