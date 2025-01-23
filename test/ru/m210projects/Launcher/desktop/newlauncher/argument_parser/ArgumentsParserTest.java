package ru.m210projects.Launcher.desktop.newlauncher.argument_parser;

import org.junit.jupiter.api.Test;
import ru.m210projects.Launcher.desktop.newlauncher.argument_parser.commands.Command;
import ru.m210projects.Launcher.desktop.newlauncher.entries.Game;
import ru.m210projects.Launcher.desktop.newlauncher.ui.HelpException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ArgumentsParserTest {

    @Test
    public void testRegisterAndRetrieveCommand() {
        ArgumentsParser parser = new ArgumentsParser(new String[]{});

        Command mockCommand = new MockCommand("Mock command help");

        parser.registerCommand("mock", mockCommand, "m", "mk");

        assertEquals(mockCommand, parser.getCommand("mock"));
        assertEquals(mockCommand, parser.getCommand("m"));
        assertEquals(mockCommand, parser.getCommand("mk"));
        assertNull(parser.getCommand("unknown"));
    }

    @Test
    public void testParsePathCommand() {
        assertThrows(RuntimeException.class, () -> {
            String[] args = {"-path", "/some/path"};
            new ArgumentsParser(args);
        });
    }

    @Test
    public void testParseHelpCommand() {
        assertThrows(HelpException.class, () -> {
            String[] args = {"-help"};
            new ArgumentsParser(args);
        });

        assertThrows(HelpException.class, () -> {
            String[] args = {"-?"};
            new ArgumentsParser(args);
        });

        assertThrows(HelpException.class, () -> {
            String[] args = {"/?"};
            new ArgumentsParser(args);
        });
    }

    @Test
    public void testParseGameArgument() {
        String[] args = {"game1", "game2", "-force_update"};
        ArgumentsParser parser = new ArgumentsParser(args);

        List<String> otherArgs = parser.getOtherArguments();
        assertEquals(2, otherArgs.size());
        assertTrue(otherArgs.contains("game1"));
        assertTrue(otherArgs.contains("game2"));
        assertTrue(parser.isForceUpdate());
    }

    @Test
    public void testForceUpdateCommand() {
        String[] args = {"-force_update"};
        ArgumentsParser parser = new ArgumentsParser(args);

        assertTrue(parser.isForceUpdate());
    }

    @Test
    public void testUnknownCommand() {
        String[] args = {"-unknown_command"};
        ArgumentsParser parser = new ArgumentsParser(args);

        List<String> otherArgs = parser.getOtherArguments();
        assertEquals(1, otherArgs.size());
        assertTrue(otherArgs.contains("-unknown_command"));
    }

    @Test
    public void testBadCommand() {
        RuntimeException thrown = assertThrows(RuntimeException.class, () -> {
            new ArgumentsParser(new String[]{"-game", "-name", "Wang"});
        });
        assertEquals("Argument expected after -game", thrown.getMessage());

        thrown = assertThrows(RuntimeException.class, () -> {
            new ArgumentsParser(new String[]{"-game", "Shadow_Warrior", "-path" });
        });
        assertEquals("Argument expected after -path", thrown.getMessage());
    }

    @Test
    public void testMultipleCommands() {
        ArgumentsParser parser = new ArgumentsParser(new String[]{"-settings", "-name", "Wang", "-players", "2", "-game", "Shadow Warrior", });

        List<String> otherArgs = parser.getOtherArguments();
        assertEquals(4, otherArgs.size());
        assertEquals("-name", otherArgs.get(0));
        assertEquals("Wang", otherArgs.get(1));
        assertEquals("-players", otherArgs.get(2));
        assertEquals("2", otherArgs.get(3));
        assertEquals(Game.SHADOW_WARRIOR, parser.getGame());
        assertTrue(parser.showLauncher());
    }

    @Test
    public void testNameCommand() {
        ArgumentsParser parser = new ArgumentsParser(new String[]{"-name", "Caleb"});

        List<String> otherArgs = parser.getOtherArguments();
        assertEquals(2, otherArgs.size());
        assertTrue(otherArgs.contains("-name"));
        assertTrue(otherArgs.contains("Caleb"));
    }

    @Test
    public void testParseGameCommands() {
        ArgumentsParser parser = new ArgumentsParser(new String[]{"-game", "blood"});
        assertEquals(Game.BLOOD, parser.getGame());

        parser = new ArgumentsParser(new String[]{"-game", "Duke Nukem 3D"});
        assertEquals(Game.DUKE_NUKEM_3D, parser.getGame());
        parser = new ArgumentsParser(new String[]{"-game", "Duke_Nukem_3D"});
        assertEquals(Game.DUKE_NUKEM_3D, parser.getGame());

        parser = new ArgumentsParser(new String[]{"-game", "LEGEND_OF_THE_SEVEN_PALADINS"});
        assertEquals(Game.LEGEND_OF_THE_SEVEN_PALADINS, parser.getGame());
        parser = new ArgumentsParser(new String[]{"-game", "legend_of_the_seven_paladins"});
        assertEquals(Game.LEGEND_OF_THE_SEVEN_PALADINS, parser.getGame());
        parser = new ArgumentsParser(new String[]{"-game", "Seven Paladins"});
        assertEquals(Game.LEGEND_OF_THE_SEVEN_PALADINS, parser.getGame());
        parser = new ArgumentsParser(new String[]{"-game", "seven paladins"});
        assertEquals(Game.LEGEND_OF_THE_SEVEN_PALADINS, parser.getGame());
        parser = new ArgumentsParser(new String[]{"-game", "Lot7P"});
        assertEquals(Game.LEGEND_OF_THE_SEVEN_PALADINS, parser.getGame());
        parser = new ArgumentsParser(new String[]{"-game", "lot7p"});
        assertEquals(Game.LEGEND_OF_THE_SEVEN_PALADINS, parser.getGame());
    }

    private static class MockCommand extends Command {

        public MockCommand(String helpText) {
            super(helpText, 0);
        }

        @Override
        public void execute(ArgumentsParser parser, List<String> arguments) {
        }
    }
}