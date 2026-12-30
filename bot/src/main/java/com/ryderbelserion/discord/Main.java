import com.ryderbelserion.discord.api.options.OptionsManager;
import com.ryderbelserion.discord.api.options.types.TokenOption;
import com.ryderbelserion.discord.bot.Beidou;

void main(String[] args) {
    final OptionsManager manager = new OptionsManager();

    manager.init(args);

    manager.getOptionByName("token").ifPresent(action -> {
        manager.getOption().ifPresent(option -> {
            final TokenOption tokenOption = (TokenOption) action;

            tokenOption.getValue(option).ifPresentOrElse(token -> new Beidou(token, manager).init(), () -> {
                throw new RuntimeException("Failed to start Discord Bot, Token not found!");
            });
        });
    });
}